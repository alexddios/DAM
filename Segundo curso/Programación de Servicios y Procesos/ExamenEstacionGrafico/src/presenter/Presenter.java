package presenter;

import model.Foto;
import model.IModel;
import view.IView;

public class Presenter implements IPresenter {
    private final IModel model;
    private final IView view;

    public Presenter(IModel model, IView view) {
        this.model = model;
        this.view = view;
    }

    @Override
    public void abrir() {
        view.mostrar();
    }

    @Override
    public void iniciar() {
        model.iniciar();
    }

    @Override
    public Foto getFoto() {
        return model.getFoto();
    }
}
