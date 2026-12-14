package view;

import model.Foto;
import model.VehiculoFoto;

import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Path2D;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;

/** El juego: compara cada foto con la anterior, anima lo que ha cambiado y lo pinta. */
public class Escena {
    public static final int ANCHO = 1000;
    private static final int MARCADOR = 50;
    private static final int ALTO_ESTACION = 447;
    private static final int ALTO_AEREA = 366;
    public static final int ALTO = MARCADOR + ALTO_ESTACION + ALTO_AEREA;

    // Coordenadas sobre las figuras originales.
    static final double CARRIL_COLA = 337;
    static final double CARRIL_SALIDA = 405;
    private static final double[] HUECOS_COLA = {525, 390, 247, 97};
    private static final double[] PLAZA_AEREA = {695, 811, 928, 1045};
    private static final double[] PLAZA_X = {217, 449, 690, 921};
    private static final int[] CABLE_X = {235, 469, 705, 941};

    private static final Color VERDE = new Color(72, 220, 110);
    private static final Color AMARILLO = new Color(255, 205, 50);
    private static final Color ROJO = new Color(240, 72, 62);
    private static final Color PANEL = new Color(25, 42, 56);
    private static final Color CARTEL = new Color(20, 30, 45, 225);

    private final Catalogo catalogo;
    private final Imagenes imagenes = new Imagenes();
    private final Map<Integer, Actor> actores = new TreeMap<>();   // recorrido por orden de llegada
    private final List<Efecto> efectos = new ArrayList<>();
    private final Random azar = new Random();

    private long anterior;
    private long comienzo;
    private long fin;
    private long ultimaCargaVista;
    private int salidas;
    private int suministradaVista;
    private boolean jugando;

    public Escena(Catalogo catalogo) {
        this.catalogo = catalogo;
    }

    public void pintar(Graphics2D g, Foto f, long ahora) {
        double segundos = anterior == 0 ? 0 : Math.min(0.1, (ahora - anterior) / 1000.0);
        anterior = ahora;
        actualizar(f, ahora, segundos);

        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);

        estacion((Graphics2D) g.create(), f, ahora);
        aerea((Graphics2D) g.create(), f);
        marcador(g, f, ahora);
        pantallas(g, f, ahora);
    }

    // ------------------------------------------------------------------ estado

    private void actualizar(Foto f, long ahora, double segundos) {
        if (f.enMarcha() && (!jugando || f.suministrada() < suministradaVista)) {
            actores.clear();
            efectos.clear();
            comienzo = ahora;
            fin = 0;
            ultimaCargaVista = 0;
        }
        jugando = f.enMarcha();
        suministradaVista = f.suministrada();
        if (f.terminada() && fin == 0) {
            fin = ahora;
        }

        for (int i = 0; i < f.cola().size(); i++) {
            VehiculoFoto v = f.cola().get(i);
            Actor a = actor(v);
            if (a.destino != i) {
                a.destino = i;
                double x = i < HUECOS_COLA.length ? HUECOS_COLA[i] : -90;
                a.ir(new double[]{x, CARRIL_COLA});
            }
        }
        for (int i = 0; i < f.plazas().length; i++) {
            VehiculoFoto v = f.plazas()[i];
            if (v == null) {
                continue;
            }
            Actor a = actor(v);
            a.plaza = i;
            if (v.cargada() > a.cargada) {
                efectos.add(new Efecto("+" + (v.cargada() - a.cargada), VERDE,
                        sx(PLAZA_X[i]) + azar.nextInt(70) - 35, sy(505), 0, -45, 0.5));
                a.cargada = v.cargada();
            }
        }
        for (VehiculoFoto v : f.fuera()) {
            actor(v).terminado = true;
        }
        if (f.ultimaCarga() > 0 && f.ultimaCarga() != ultimaCargaVista) {
            ultimaCargaVista = f.ultimaCarga();
            chispas(sx(640), sy(200), AMARILLO, 60);
            efectos.add(new Efecto("+70", AMARILLO, ANCHO / 2.0, sy(300), 0, -40, 1.4));
        }

        circular(segundos);
        for (Actor a : actores.values()) {
            if (a.fase == Actor.SALIENDO) {
                a.entrada = Math.max(0, a.entrada - 4 * segundos);
            } else if (a.fase != Actor.COLA && !hayCocheSaliendo(a.plaza)) {
                a.entrada = Math.min(1, a.entrada + 5 * segundos);
            }
        }
        Iterator<Efecto> it = efectos.iterator();
        while (it.hasNext()) {
            if (!it.next().avanzar(segundos)) {
                it.remove();
            }
        }
    }

    // ------------------------------------------------------------------ tráfico

    /** Cambia cada coche de fase cuando puede y lo mueve sin pisar a los demás. */
    private void circular(double segundos) {
        for (Actor a : actores.values()) {
            if (a.fase == Actor.COLA && a.plaza >= 0) {
                if (esSuTurno(a) && plazaLibre(a)) {
                    a.fase = Actor.ENTRANDO;
                    // los vehículos largos aparcan algo más arriba para no invadir el carril
                    double fondo = Math.min(247, 306 - caja(a, 0, 0, true).getHeight() / 2);
                    a.ir(new double[]{PLAZA_AEREA[a.plaza], CARRIL_COLA}, new double[]{PLAZA_AEREA[a.plaza], fondo});
                } else if (a.destino != 0) {
                    a.destino = 0;
                    a.ir(new double[]{HUECOS_COLA[0], CARRIL_COLA});
                }
            } else if (a.fase == Actor.APARCADO && a.terminado && pasoLibre(a)) {
                salir(a);
            }
        }
        for (Actor a : actores.values()) {
            avanzar(a, 1100 * segundos);
            if (a.fase == Actor.ENTRANDO && a.ruta.isEmpty()) {
                a.fase = Actor.APARCADO;
                a.vertical = true;
            }
        }
    }

    private void salir(Actor a) {
        a.fase = Actor.SALIENDO;
        a.turnoSalida = ++salidas;
        a.vertical = true;
        double px = PLAZA_AEREA[a.plaza];
        a.ir(new double[]{px, CARRIL_SALIDA}, new double[]{1450, CARRIL_SALIDA});
        chispas(sx(PLAZA_X[a.plaza]), sy(470), VERDE, 24);
        efectos.add(new Efecto("¡CARGADO!", Color.WHITE, sx(PLAZA_X[a.plaza]), sy(520), 0, -30, 1.0));
    }

    /** Nadie que llegara antes sigue esperando fuera. */
    private boolean esSuTurno(Actor a) {
        for (Actor b : actores.values()) {
            if (b.id < a.id && b.fase == Actor.COLA) {
                return false;
            }
        }
        return true;
    }

    private boolean plazaLibre(Actor nuevo) {
        for (Actor b : actores.values()) {
            if (b != nuevo && b.plaza == nuevo.plaza && (b.fase == Actor.ENTRANDO || b.fase == Actor.APARCADO)) {
                return false;
            }
        }
        return true;
    }

    private boolean hayCocheSaliendo(int plaza) {
        for (Actor b : actores.values()) {
            if (b.plaza == plaza && b.fase == Actor.SALIENDO && b.entrada > 0) {
                return true;
            }
        }
        return false;
    }

    /** Antes de salir mira que nadie esté cruzando por delante de su plaza ni venga saliendo. */
    private boolean pasoLibre(Actor a) {
        double px = PLAZA_AEREA[a.plaza];
        Rectangle2D paso = new Rectangle2D.Double(px - 36, 200, 72, CARRIL_SALIDA - 170);
        for (Actor b : actores.values()) {
            if (b == a || b.fase == Actor.APARCADO || b.x <= -80) {
                continue;
            }
            boolean vieneSaliendo = b.fase == Actor.SALIENDO && b.x < px + 140;
            if (vieneSaliendo || caja(b, b.x, b.y, b.vertical).intersects(paso)) {
                return false;
            }
        }
        return true;
    }

    private void avanzar(Actor a, double paso) {
        while (paso > 0 && !a.ruta.isEmpty()) {
            double[] p = a.ruta.peek();
            double dx = p[0] - a.x;
            double dy = p[1] - a.y;
            double d = Math.hypot(dx, dy);
            if (d == 0) {
                a.ruta.poll();
                continue;
            }
            double trozo = Math.min(Math.min(6, paso), d);
            double x = a.x + dx / d * trozo;
            double y = a.y + dy / d * trozo;
            boolean vertical = Math.abs(dy) > Math.abs(dx);
            if (chocaria(a, x, y, vertical)) {
                return;
            }
            a.x = x;
            a.y = y;
            a.vertical = vertical;
            paso -= trozo;
            if (trozo == d) {
                a.ruta.poll();
            }
        }
        if (a.ruta.isEmpty() && a.fase == Actor.COLA) {
            a.vertical = false;
        }
    }

    /** Preferencia: primero quien sale; en la cola, quien llegó antes. */
    private boolean chocaria(Actor a, double x, double y, boolean vertical) {
        Rectangle2D mia = caja(a, x, y, vertical);
        for (Actor b : actores.values()) {
            // los aparcados están fuera del carril y la plaza ya se reserva aparte
            if (b == a || b.fase == Actor.APARCADO || b.x <= -80 && b.id > a.id) {
                continue;
            }
            boolean preferencia = a.fase == Actor.SALIENDO
                    ? b.fase == Actor.SALIENDO && b.turnoSalida < a.turnoSalida
                    : b.fase == Actor.SALIENDO || b.id < a.id;
            boolean seAcerca = Math.hypot(b.x - x, b.y - y) < Math.hypot(b.x - a.x, b.y - a.y);
            Rectangle2D suya = caja(b, b.x, b.y, b.vertical);
            if (b.fase == Actor.SALIENDO && b.vertical && a.fase != Actor.SALIENDO) {
                suya = suya.createUnion(caja(b, b.x, CARRIL_SALIDA, false));   // hueco para su giro
            }
            if (preferencia && seAcerca && b.x < 1420 && mia.intersects(suya)) {
                return true;
            }
        }
        return false;
    }

    private Rectangle2D caja(Actor a, double x, double y, boolean vertical) {
        Catalogo.Aspecto aspecto = catalogo.get(a.tipo);
        BufferedImage imagen = imagenes.get(vertical ? aspecto.plaza() : aspecto.cola());
        return new Rectangle2D.Double(x - imagen.getWidth() / 2.0 + 2, y - imagen.getHeight() / 2.0 + 2,
                imagen.getWidth() - 4, imagen.getHeight() - 4);
    }

    private Actor actor(VehiculoFoto v) {
        Actor a = actores.get(v.id());
        if (a == null) {
            a = new Actor(v.id(), v.tipo());
            actores.put(v.id(), a);
        }
        return a;
    }

    private void chispas(double x, double y, Color color, int cuantas) {
        for (int i = 0; i < cuantas; i++) {
            double angulo = azar.nextDouble() * Math.PI * 2;
            double v = 60 + azar.nextInt(160);
            efectos.add(new Efecto(null, color, x, y, Math.cos(angulo) * v, Math.sin(angulo) * v,
                    0.4 + azar.nextDouble() * 0.6));
        }
    }

    // De coordenadas de la figura 1 a pantalla.
    private double sx(double x) {
        return (x - 10) * ANCHO / 1306.0;
    }

    private double sy(double y) {
        return MARCADOR + (y - 24) * ALTO_ESTACION / 584.0;
    }

    // ------------------------------------------------------------------ figura 1

    private void estacion(Graphics2D g, Foto f, long ahora) {
        g.translate(0, MARCADOR);
        g.clipRect(0, 0, ANCHO, ALTO_ESTACION);
        g.scale(ANCHO / 1306.0, ALTO_ESTACION / 584.0);
        g.translate(-10, -24);
        g.drawImage(imagenes.get(catalogo.estacion), 0, 0, null);

        reserva(g, f, ahora);
        for (int i = 0; i < 4; i++) {
            if (f.plazas()[i] == null) {
                cable(g, i, new Color(45, 60, 62, 190), false, ahora);
            }
        }
        for (int i = 0; i < 4; i++) {
            if (f.plazas()[i] != null) {
                boolean sinEnergia = f.energia() == 0;
                cable(g, i, sinEnergia ? ROJO : VERDE, !sinEnergia, ahora);
            }
        }
        deposito(g, f, ahora);
        for (Actor a : actores.values()) {
            if (a.plaza >= 0 && a.entrada > 0) {
                cocheDetras(g, a);
            }
        }
        for (int i = 0; i < 4; i++) {
            if (f.plazas()[i] != null) {
                etiqueta(g, f, i);
            }
        }
        g.dispose();
    }

    private void reserva(Graphics2D g, Foto f, long ahora) {
        g.setColor(PANEL);
        g.fillRoundRect(349, 140, 584, 129, 22, 22);

        Color nivel = f.energia() > 30 ? VERDE : f.energia() > 0 ? AMARILLO : ROJO;
        boolean parpadeo = f.energia() == 0 && ahora / 250 % 2 == 0;
        g.setStroke(new BasicStroke(9));
        g.setColor(parpadeo ? PANEL : nivel);
        g.drawRoundRect(372, 172, 112, 82, 14, 14);
        g.fillRect(406, 156, 44, 12);
        int barras = (f.energia() + 24) / 25;
        for (int i = 0; i < barras && i < 4; i++) {
            g.fillRect(385 + i * 23, 185, 17, 56);
        }

        if (f.reabasteciendo()) {
            long t = Math.min(3000, ahora - f.inicioReabastecimiento());
            texto(g, String.format("Reabasteciendo... %.1f s", (3000 - t) / 1000.0), 515, 178, 29, Color.WHITE);
            g.setColor(new Color(255, 255, 255, 50));
            g.fillRoundRect(515, 190, 395, 20, 20, 20);
            g.setColor(new Color(70, 165, 255));
            g.fillRoundRect(515, 190, (int) (395 * t / 3000), 20, 20, 20);
        } else if (ahora - f.ultimaCarga() < 1500) {
            texto(g, "+70 unidades", 540, 195, 40, VERDE);
        } else {
            texto(g, "Reserva de energía", 520, 180, 30, Color.WHITE);
            texto(g, f.energia() <= 30 ? "(reserva ≤ 30)" : "(compartida)", 525, 207, 24, Color.LIGHT_GRAY);
        }
        texto(g, String.valueOf(f.energia()), 535, 253, 50, nivel);
        texto(g, "/ 100  unidades", 645, 251, 32, Color.WHITE);
    }

    private void cable(Graphics2D g, int i, Color color, boolean fluye, long ahora) {
        int salida = i < 2 ? 589 : 604;
        Path2D camino = new Path2D.Double();
        camino.moveTo(salida, 284);
        camino.lineTo(salida, 313);
        camino.lineTo(CABLE_X[i], 313);
        camino.lineTo(CABLE_X[i], 352);
        g.setStroke(new BasicStroke(9, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.setColor(color);
        g.draw(camino);
        if (fluye) {
            g.setStroke(new BasicStroke(6, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND, 1,
                    new float[]{2, 34}, 36 - (ahora / 8 % 36)));
            g.setColor(Color.WHITE);
            g.draw(camino);
        }
    }

    private void deposito(Graphics2D g, Foto f, long ahora) {
        if (!f.reabasteciendo()) {
            return;
        }
        double subida = Math.min(1, (ahora - f.inicioReabastecimiento()) / 350.0);
        BufferedImage imagen = imagenes.get(catalogo.deposito);
        int alto = (int) (imagen.getHeight() * 1.65 * subida);
        g.drawImage(imagen, 1036, 552 - alto, (int) (imagen.getWidth() * 1.5), alto, null);
        g.setStroke(new BasicStroke(12, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND, 1,
                new float[]{10, 22}, 32 - (ahora / 10 % 32)));
        g.setColor(new Color(80, 190, 255));
        g.drawLine(1099, 380, 1099, 215);
        g.drawLine(1099, 215, 940, 215);
    }

    private void cocheDetras(Graphics2D base, Actor a) {
        Catalogo.Aspecto aspecto = catalogo.get(a.tipo);
        BufferedImage imagen = imagenes.get(aspecto.atras());
        double falta = 1 - a.entrada * a.entrada * (3 - 2 * a.entrada);
        double escala = aspecto.escalaAtras() * (1 + 0.3 * falta);
        int ancho = (int) (imagen.getWidth() * escala);
        int alto = (int) (imagen.getHeight() * escala);
        Graphics2D g = (Graphics2D) base.create();
        g.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, (float) Math.min(1, a.entrada * 1.6)));
        int x = (int) PLAZA_X[a.plaza] - ancho / 2;
        int suelo = (int) (552 + 75 * falta);
        g.setColor(new Color(0, 0, 0, 60));
        g.fillOval(x + 5, suelo - 16, ancho - 10, 22);
        g.drawImage(imagen, x, suelo - alto, ancho, alto, null);
        g.dispose();
    }

    private void etiqueta(Graphics2D g, Foto f, int i) {
        VehiculoFoto v = f.plazas()[i];
        int x = (int) PLAZA_X[i] - 86;
        g.setColor(CARTEL);
        g.fillRoundRect(x, 402, 172, 38, 16, 16);
        String nombre = f.energia() == 0 ? "Sin energía" : "Vehículo " + v.id();
        texto(g, nombre, x + 10, 420, 17, f.energia() == 0 ? ROJO : Color.WHITE);
        derecha(g, v.cargada() + "/" + v.pedida(), x + 162, 420, 17, Color.WHITE);
        for (int u = 0; u < v.pedida(); u++) {
            g.setColor(u < v.cargada() ? VERDE : new Color(255, 255, 255, 55));
            int desde = x + 10 + u * 152 / v.pedida();
            g.fillRect(desde, 426, Math.max(2, 152 / v.pedida() - 2), 9);
        }
    }

    // ------------------------------------------------------------------ figura 2

    private void aerea(Graphics2D g, Foto f) {
        g.translate(0, MARCADOR + ALTO_ESTACION);
        g.clipRect(0, 0, ANCHO, ALTO_AEREA);
        g.scale(ANCHO / 1340.0, ALTO_AEREA / 490.0);
        g.translate(-10, -25);
        g.drawImage(imagenes.get(catalogo.aerea), 0, 0, null);

        for (Actor a : actores.values()) {
            if (a.x > -80 && a.x < 1420) {
                Catalogo.Aspecto aspecto = catalogo.get(a.tipo);
                BufferedImage imagen = imagenes.get(a.vertical ? aspecto.plaza() : aspecto.cola());
                int x = (int) a.x - imagen.getWidth() / 2;
                int y = (int) a.y - imagen.getHeight() / 2;
                g.drawImage(imagen, x, y, null);
                g.setColor(CARTEL);
                // el número va fuera del dibujo: encima de lado, debajo en la plaza
                int chapa = a.vertical ? y + imagen.getHeight() - 14 : y - 22;
                g.fillOval((int) a.x - 13, chapa, 26, 26);
                centrado(g, String.valueOf(a.id), (int) a.x, chapa + 19, 16, Color.WHITE);
            }
        }
        int sinSitio = f.cola().size() - HUECOS_COLA.length;
        if (sinSitio > 0) {
            g.setColor(CARTEL);
            g.fillRoundRect(20, 374, 70, 34, 17, 17);   // debajo del carril, junto a la entrada
            centrado(g, "+" + sinSitio, 55, 398, 22, AMARILLO);
        }
        g.dispose();
    }

    // ------------------------------------------------------------------ interfaz

    private void marcador(Graphics2D g, Foto f, long ahora) {
        g.setColor(new Color(14, 22, 34));
        g.fillRect(0, 0, ANCHO, MARCADOR);
        long t = comienzo == 0 ? 0 : (fin > 0 ? fin : ahora) - comienzo;
        casilla(g, "ATENDIDOS", f.fuera().size() + " / 20", 20, VERDE);
        casilla(g, "EN COLA", String.valueOf(f.cola().size()), 220, Color.WHITE);
        casilla(g, "SUMINISTRADO", String.valueOf(f.suministrada()), 390, AMARILLO);
        casilla(g, "RECARGAS", String.valueOf(f.reabastecimientos()), 610, new Color(110, 190, 255));
        casilla(g, "TIEMPO", String.format("%02d:%04.1f", t / 60000, (t % 60000) / 1000.0), 820, Color.WHITE);

        for (Efecto e : efectos) {
            float alfa = (float) Math.max(0, Math.min(1, 2 * (1 - e.edad / e.duracion)));
            Graphics2D capa = (Graphics2D) g.create();
            capa.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alfa));
            if (e.texto == null) {
                capa.setColor(e.color);
                capa.fillOval((int) e.x - 3, (int) e.y - 3, 7, 7);
            } else {
                int tam = e.texto.equals("+70") ? 72 : e.texto.startsWith("¡") ? 24 : 20;
                centrado(capa, e.texto, (int) e.x + 2, (int) e.y + 2, tam, Color.BLACK);
                centrado(capa, e.texto, (int) e.x, (int) e.y, tam, e.color);
            }
            capa.dispose();
        }
        if (f.energia() == 0 && f.enMarcha()) {
            g.setStroke(new BasicStroke(10));
            g.setColor(new Color(240, 60, 50, (int) (90 + 80 * Math.sin(ahora / 120.0))));
            g.drawRect(5, MARCADOR + 5, ANCHO - 10, ALTO - MARCADOR - 10);
        }
    }

    private boolean todosFuera() {
        for (Actor a : actores.values()) {
            if (a.x < 1420) {
                return false;
            }
        }
        return true;
    }

    private void casilla(Graphics2D g, String titulo, String valor, int x, Color color) {
        texto(g, titulo, x, 18, 11, new Color(150, 165, 185));
        texto(g, valor, x, 41, 22, color);
    }

    private void pantallas(Graphics2D g, Foto f, long ahora) {
        boolean inicio = !f.enMarcha() && !f.terminada();
        boolean final_ = f.terminada() && ahora - fin > 800 && (todosFuera() || ahora - fin > 5000);
        if (!inicio && !final_) {
            return;
        }
        g.setColor(new Color(8, 14, 26, 165));
        g.fillRect(0, MARCADOR, ANCHO, ALTO - MARCADOR);
        g.setColor(CARTEL);
        g.fillRoundRect(200, 250, 600, 280, 40, 40);
        g.setStroke(new BasicStroke(4));
        g.setColor(VERDE);
        g.drawRoundRect(200, 250, 600, 280, 40, 40);
        if (inicio) {
            centrado(g, "ESTACIÓN DE RECARGA", 500, 325, 40, Color.WHITE);
            centrado(g, "20 vehículos · 4 plazas · 100 de energía", 500, 370, 20, Color.LIGHT_GRAY);
            centrado(g, "Haz que todos salgan cargados", 500, 400, 20, Color.LIGHT_GRAY);
        } else {
            centrado(g, "¡ESTACIÓN CERRADA!", 500, 320, 42, AMARILLO);
            centrado(g, "Vehículos atendidos: " + f.fuera().size(), 500, 362, 22, Color.WHITE);
            centrado(g, "Energía suministrada: " + f.suministrada(), 500, 392, 22, Color.WHITE);
            centrado(g, "Reabastecimientos: " + f.reabastecimientos() + "   ·   Restante: " + f.energia(),
                    500, 422, 22, Color.WHITE);
        }
        if (ahora / 500 % 2 == 0) {
            centrado(g, inicio ? "PULSA ENTER PARA EMPEZAR" : "ENTER PARA REPETIR", 500, 485, 26, VERDE);
        }
    }

    private void texto(Graphics2D g, String t, int x, int y, int tam, Color color) {
        g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, tam));
        g.setColor(color);
        g.drawString(t, x, y);
    }

    private void centrado(Graphics2D g, String t, int x, int y, int tam, Color color) {
        g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, tam));
        FontMetrics m = g.getFontMetrics();
        texto(g, t, x - m.stringWidth(t) / 2, y, tam, color);
    }

    private void derecha(Graphics2D g, String t, int x, int y, int tam, Color color) {
        g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, tam));
        texto(g, t, x - g.getFontMetrics().stringWidth(t), y, tam, color);
    }
}
