import model.IModel;
import model.Model;
import presenter.IPresenter;
import presenter.Presenter;
import view.IView;
import view.Palette;
import view.View;

// Punto de entrada: es el único sitio donde aparecen las clases concretas.
// Crea las tres piezas del MVP, las conecta y arranca la aplicación.
void main() {
    IModel model = new Model();
    // La vista recibe la paleta desde fuera: no la crea ella
    IView view = new View(Palette.createPalette());
    IPresenter presenter = new Presenter(model, view);
    presenter.start(); // arranca los hilos y muestra la ventana
}
