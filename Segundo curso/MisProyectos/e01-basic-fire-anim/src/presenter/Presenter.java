package presenter;

import config.Config;
import config.Estado;
import model.IModel;
import view.IView;

// Intermediario: es la única pieza que conoce al modelo y a la vista,
// y depende de sus interfaces, no de las clases concretas.
public class Presenter implements IPresenter{
    private final IModel model;
    private final IView view;

    public Presenter(IModel model, IView view) {
        this.model = model;
        this.view = view;
    }

    // El orden importa: la vista necesita al presenter antes de arrancar
    @Override
    public void start(){
        view.setPresenter(this);
        model.start();
        view.start();
    }

    @Override
    public void iniciar() {
        model.iniciar();
    }

    // Si está parado no tiene sentido pausar: se ignora
    @Override
    public void pausar() {
        if(model.getEstado() == Estado.PARADO){
            return;
        }
        model.pausar();
    }

    @Override
    public void parar() {
        model.parar();
    }

    @Override
    public int[][] getTemperatures() {
        return model.getTemperatures();
    }

    // Valida antes de tocar el modelo; si hay error lo muestra la vista
    @Override
    public void aplicarConfig(Config config) {
        String error = validar(config);
        if (error != null){
            view.mostrarError(error);
            return;
        }
        model.aplicarConfig(config);
    }

    @Override
    public Estado getEstado() {
       return model.getEstado();
    }

    @Override
    public int getPasos() {
        return model.getPasos();
    }

    @Override
    public Config getConfig() {
        return model.getConfig();
    }

    // Devuelve el mensaje del primer error encontrado, o null si todo es correcto
    private String validar(Config c){
        if (c.chispas() < Config.CHISPAS_MIN || c.chispas()> Config.CHISPAS_MAX){
            return String.format("Las chispas no pueden ser menor a %d o mayor a %d",
                    Config.CHISPAS_MIN,Config.CHISPAS_MAX);
        }
        if (c.puntosFrios() < Config.PUNTO_FRIO_MIN || c.puntosFrios() > Config.PUNTO_FRIO_MAX){
            return String.format("Los puntos fríos no pueden ser menor a %d o mayor a %d",
                    Config.PUNTO_FRIO_MIN,Config.PUNTO_FRIO_MAX);
        }
        if (c.enfriamiento() < Config.ENFRIAMIENTO_MIN || c.enfriamiento()>Config.ENFRIAMIENTO_MAX){
            return String.format("El enfriamiento no puede ser menor a %d o mayor a %d",
                    Config.ENFRIAMIENTO_MIN,Config.ENFRIAMIENTO_MAX);
        }
        return null;
    }
}