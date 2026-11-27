import assets.Catalogo;
import model.IModel;
import model.Modelo;
import presenter.IPresenter;
import presenter.Presenter;
import view.IView;
import view.View;

import javax.swing.*;

/**
 * Punto de entrada: crea todas las piezas y se las pasa a quien las necesita (inyección de dependencias).
 * Es el único sitio donde se configura qué imágenes hay y cómo son.
 */
public class Main {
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

                    // 2. El modelo solo guarda números; la vista recibe el catálogo para cargar las imágenes
                    IModel model = new Modelo();
                    IView view = new View(catalogo);

                    // 3. El presenter recibe modelo y vista y lo pone todo en marcha
                    IPresenter presenter = new Presenter(model,view);
                    presenter.start();
                }
        );
    }
}
