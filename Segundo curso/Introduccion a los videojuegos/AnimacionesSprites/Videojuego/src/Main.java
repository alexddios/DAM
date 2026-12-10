import assets.Catalogo;
import model.IModel;
import model.Modelo;
import presenter.IPresenter;
import presenter.Presenter;
import view.IView;
import view.View;

import javax.swing.*;
import java.awt.*;

/**
 * Punto de entrada: crea todas las piezas y se las pasa a quien las necesita (inyección de dependencias).
 * Es el único sitio donde se configura qué imágenes hay y cómo son.
 */
public class Main {
    // Píxeles de la altura de la pantalla que NO son lienzo: barra de título, panel de botones y barra de tareas
    private static final int MARGEN = 58;   // medido: 28 de título + 30 de barra de tareas

    public static void main(String[] args) {
        // Swing se crea y se maneja en su propio hilo (Event Dispatch Thread)
        SwingUtilities.invokeLater(
                () -> {
                    // 1. El catálogo: qué imágenes hay. Va primero porque la vista lo necesita al crearse.
                    //    id, ruta, columnas, filas, pasos
                    Catalogo catalogo = new Catalogo();
                    catalogo.registrar("Planeta","res/Planet.png",1,1,1);
                    catalogo.registrar("Nave","res/Spaceship.png",1,1,1);
                    catalogo.registrar("Nave 1","res/spaceship-03.png",1,1,1);
                    catalogo.registrar("Nave 2","res/spaceship-07.png",1,1,1);
                    catalogo.registrar("Nave 3","res/spaceship-12.png",1,1,1);
                    catalogo.registrar("Torpedo","res/Torpedo.png",1,1,1);

                    // 2. Tamaño del mundo: el de la pantalla, quitando al alto lo que no es lienzo.
                    //    Se calcula aquí y se pasa a modelo y vista para que siempre coincidan.
                    Dimension pantalla = Toolkit.getDefaultToolkit().getScreenSize();
                    int ancho = pantalla.width;
                    int alto = pantalla.height - MARGEN;

                    // El modelo solo guarda números; la vista recibe además el catálogo para cargar las imágenes
                    IModel model = new Modelo(ancho,alto);
                    IView view = new View(catalogo, ancho, alto);

                    // 3. El presenter recibe modelo y vista y lo pone todo en marcha
                    IPresenter presenter = new Presenter(model,view);
                    presenter.start();
                }
        );
    }
}
