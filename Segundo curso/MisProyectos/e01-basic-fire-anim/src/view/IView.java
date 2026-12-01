package view;

import presenter.IPresenter;


// Lo que el presentador puede pedirle a la vista
public interface IView {
    void setPresenter(IPresenter presenter); // la vista necesita al presenter para pedirle los datos
    void start();                            // muestra la ventana y arranca el hilo de repintado
    void mostrarError(String mensaje);       // enseña un aviso al usuario
}
