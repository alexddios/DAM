import model.IModel;
import model.Model;
import presenter.IPresenter;
import presenter.Presenter;
import view.IView;
import view.fuego.Palette;
import view.View;

// Punto de entrada: crea las tres capas del MVP y las inyecta en el presentador
void main() {
    // Tamaño del fuego en celdas
    final int width = 320;
    final int height = 200;
    // Paletas disponibles; la primera es la que se usa al arrancar
    List<Palette> palettes = new ArrayList<>();
    palettes.add(Palette.createPaletteClasica());
    palettes.add(Palette.createPaletteAzul());
    palettes.add(Palette.createPaletteVerde());
    IModel model = new Model(width,height);
    IView view = new View(palettes);
    IPresenter presenter = new Presenter(model, view);
    presenter.start();
}
