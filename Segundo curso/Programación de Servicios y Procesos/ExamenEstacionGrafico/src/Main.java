import model.IModel;
import model.Model;
import presenter.IPresenter;
import presenter.Presenter;
import view.Catalogo;
import view.IView;
import view.View;

public class Main {
    public static void main(String[] args) {
        IModel model = new Model();
        IView view = new View(new Catalogo());
        IPresenter presenter = new Presenter(model, view);
        view.setPresenter(presenter);
        presenter.abrir();
    }
}
