package view;

import presenter.IPresenter;


// Contrato de la vista: lo que el presenter puede pedirle
public interface IView {
    void setPresenter(IPresenter presenter); // la vista necesita al presenter para pedirle la imagen
    void start();                            // muestra la ventana y arranca el Viewer
    void mostrarError(String mensaje); // enseña un mensaje de error al usuario
}
