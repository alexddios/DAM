import model.IModel;
import model.Model;
import presenter.IPresenter;
import presenter.Presenter;
import view.IView;
import view.Palette;
import view.View;

void main() {
    final int width = 320;
    final int height = 200;
    IModel model = new Model(width,height);
    IView view = new View(Palette.createPalette());
    IPresenter presenter = new Presenter(model, view);
    presenter.start();
}
