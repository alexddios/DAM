package view;

import assets.Catalogo;
import assets.HojaInfo;
import presenter.DinamicObjectDTO;
import presenter.IPresenter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Vista: la ventana. Contiene el lienzo (ViewPanel), donde se pinta el juego.
 * Es la única parte del programa que tiene imágenes: al crearse carga las hojas del Catalogo.
 * Tiene su propio hilo, que cada FRAME_MS pide al Presenter qué hay y dónde está,
 * saca la imagen de cada una y le pasa al lienzo la lista de Sprite.
 * También escucha el teclado (KeyListener) y avisa al Presenter:
 * ← o A giran a la izquierda, → o D a la derecha, ↑ o W encienden el motor (sale fuego por la cola) y Espacio dispara.
 */
public class View implements IView,Runnable, KeyListener {
    private IPresenter presenter;
    private final JFrame frame;
    private final ViewPanel viewer;              // lienzo donde se pinta el juego
    private Map<String, SpriteSheet> hojas;              // id → hoja ya cargada y recortada

    private final int FRAME_MS = 16;             // ~60 repintados por segundo (1000 / 60)
    // Fuego de la cola mientras el motor está encendido
    private final Llama llama = new Llama();
    private static final int VUELTAS_POR_FRAME_LLAMA = 3;     // la llama cambia de frame cada 3 vueltas del hilo (~50 ms)
    private static final double SEPARACION_LLAMA = 0.7;       // del centro de la nave al centro de la llama, en tamaños de nave

    // Qué flechas de giro están pulsadas ahora mismo. Hacen falta para saber qué hacer al soltar una:
    // si la contraria sigue pulsada hay que girar hacia ella, y si no, dejar de girar.
    // Solo las toca el hilo de la ventana (los eventos de teclado), así que no necesitan volatile.
    private boolean izquierdaPulsada;
    private boolean derechaPulsada;

    private final int anchoMundo;
    private final int altoMundo;

    /**
     * @param catalogo             catálogo de hojas ya rellenado; lo crea Main y se lo pasa a la vista
     * @param anchoMundo,altoMundo tamaño del lienzo en píxeles; el mismo que recibe el modelo
     */
    public View(Catalogo catalogo,int anchoMundo,int altoMundo) {
        // 1. Cargar todas las hojas del catálogo (una SpriteSheet por id), una sola vez al arrancar
        this.hojas = new HashMap<>();

        for (String id : catalogo.getAssetIds()) {                     // todos los ids del catálogo
            HojaInfo info = catalogo.get(id);                           // sus datos
            SpriteSheet hoja = new SpriteSheet(info.ruta(), info.columnas(), info.filas(), info.pasos());
            hojas.put(id, hoja);
        }

        // 2. Montar la ventana

        this.anchoMundo = anchoMundo;
        this.altoMundo = altoMundo;
        viewer = new ViewPanel();
        viewer.setPreferredSize(new Dimension(anchoMundo, altoMundo));

        frame = new JFrame("Videojuego");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel p = new JPanel(new GridBagLayout());
        GridBagConstraints gc = new GridBagConstraints();

        // Lienzo: arriba, se queda con todo el espacio extra
        gc.gridx = 0;
        gc.gridy = 0;
        gc.weightx = 1.0;
        gc.weighty = 1.0;      // crece hacia abajo al agrandar la ventana
        gc.fill = GridBagConstraints.BOTH;
        p.add(viewer, gc);

        frame.add(p);
    }

    /**
     * Hilo de la vista: sin parar, mientras la ventana esté abierta, convierte lo que dice el Presenter
     * (un DTO por nave) en una lista nueva de Sprite y se la pasa al lienzo para que repinte.
     * La nave del jugador se añade la última para que quede encima de las demás.
     */
    @Override
    public void run() {
        int vueltaLlama = 0;   // cuenta las vueltas para saber qué frame de la llama toca
        while (true) {
            List<Sprite> sprites = new ArrayList<>();
            for (DinamicObjectDTO dto : presenter.getTorpedos()){
                sprites.add(crearSprite(dto));
            }
            for (DinamicObjectDTO dto : presenter.getMeteoritos()){
                sprites.add(crearSprite(dto));
            }

            DinamicObjectDTO nave = presenter.getNave();
            // La llama va antes que la nave para que la nave tape su base
            if (presenter.motorEncendido()) {
                sprites.add(crearLlama(nave, vueltaLlama / VUELTAS_POR_FRAME_LLAMA));
            }
            sprites.add(crearSprite(nave));
            vueltaLlama = (vueltaLlama + 1) % (llama.getNumFrames() * VUELTAS_POR_FRAME_LLAMA);
            viewer.setSprites(sprites);
            try {
                Thread.sleep(FRAME_MS);
            } catch (InterruptedException e) {
                return;
            }
        }
    }

    /**
     * Sprite del fuego del motor: un cuadrado del tamaño de la nave, detrás de ella (en sentido contrario
     * al que mira) y girado con el mismo ángulo, así sale siempre por la cola.
     */
    private Sprite crearLlama(DinamicObjectDTO nave, int frame) {
        int lado = nave.size();
        double rad = Math.toRadians(nave.angle());
        double centroNaveX = nave.x() + nave.size() / 2.0;
        double centroNaveY = nave.y() + nave.size() / 2.0;
        double distancia = nave.size() * SEPARACION_LLAMA;
        double centroLlamaX = centroNaveX - distancia * Math.cos(rad);
        double centroLlamaY = centroNaveY - distancia * Math.sin(rad);
        return new Sprite(llama.getFrame(frame), (int) (centroLlamaX - lado / 2.0), (int) (centroLlamaY - lado / 2.0), nave.angle(), lado);
    }

    /** Busca la imagen del objeto y junta todo lo que hace falta para pintarlo. */
    private Sprite crearSprite(DinamicObjectDTO dto) {
        SpriteSheet hoja = hojas.get(dto.idImagen());
        BufferedImage imagen = hoja.getFrame(0);
        return new Sprite(imagen, dto.x(), dto.y(), dto.angle(), dto.size());
    }

    /** Guarda el presenter y conecta los botones y el teclado con esta vista como listener. */
    @Override
    public void setPresenter(IPresenter presenter) {
        this.presenter=presenter;
        viewer.addKeyListener(this);   // el teclado se escucha en el lienzo, que es quien recibe el foco
    }


    /** Muestra la ventana, da el foco al lienzo para que reciba las teclas y arranca el hilo de repintado. */
    @Override
    public void start() {
        frame.pack();
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);   // la ventana se abre maximizada
        frame.setVisible(true);
        viewer.requestFocusInWindow();
        Thread thread = new Thread(this,"videojuego-view");
        thread.setDaemon(true);   // daemon: no impide que el programa termine al cerrar la ventana
        thread.start();
    }

    /** No se usa: las flechas no generan "tecla escrita", así que se trabaja con keyPressed y keyReleased. */
    @Override
    public void keyTyped(KeyEvent e) {

    }

    /** Pulsar una tecla: ←/A y →/D giran (y se apunta que están pulsadas) y ↑/W enciende el motor. */
    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT,KeyEvent.VK_A -> {
                izquierdaPulsada = true;
                presenter.girarIzquierda();
            }
            case KeyEvent.VK_RIGHT,KeyEvent.VK_D  -> {
               derechaPulsada = true;
               presenter.girarDerecha();
            }
            case KeyEvent.VK_UP,KeyEvent.VK_W -> presenter.encenderMotor();
            case KeyEvent.VK_SPACE -> presenter.disparar();
        }
    }

    /**
     * Soltar una tecla: ↑/W apaga el motor. Al soltar una tecla de giro se mira la contraria:
     * si sigue pulsada se gira hacia ella, y si no, se deja de girar.
     */
    @Override
    public void keyReleased(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT,KeyEvent.VK_A  -> {
                izquierdaPulsada = false;
                if (derechaPulsada) {
                    presenter.girarDerecha();    // la derecha sigue pulsada
                } else {
                    presenter.dejarGirar();      // no queda ninguna flecha pulsada
                }
            }
            case KeyEvent.VK_RIGHT,KeyEvent.VK_D -> {
                derechaPulsada = false;
                if (izquierdaPulsada){
                    presenter.girarIzquierda();
                }else{
                    presenter.dejarGirar();
                }
            }
            case KeyEvent.VK_UP,KeyEvent.VK_W  -> presenter.apagarMotor();
        }
    }
}
