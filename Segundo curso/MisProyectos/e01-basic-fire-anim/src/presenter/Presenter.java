package presenter;

import config.Config;
import config.Estado;
import model.IModel;
import view.IView;

// Intermediario: es el único que habla con el modelo y con la vista
public class Presenter implements IPresenter{
    private final IModel model;
    private final IView view;

    public Presenter(IModel model, IView view) {
        this.model = model;
        this.view = view;
    }

    // La vista necesita el presentador antes de arrancar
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

    // Pausar estando parado no tiene sentido, así que se ignora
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

    // Solo llega al modelo una configuración válida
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

    @Override
    public int getWidth() {
        return model.getWidth();
    }

    @Override
    public int getHeight() {
        return model.getHeight();
    }

    @Override
    public void encender(int x, int y) {
        model.encender(x,y);
    }

    // Devuelve el mensaje del primer error, o null si todo es correcto
    private String validar(Config c){
        if (c.chispas() < Config.CHISPAS_MIN || c.chispas()> Config.CHISPAS_MAX){
            return String.format("Las chispas no pueden ser menor que %d o mayor que %d",
                    Config.CHISPAS_MIN,Config.CHISPAS_MAX);
        }
        if (c.puntosFrios() < Config.PUNTO_FRIO_MIN || c.puntosFrios() > Config.PUNTO_FRIO_MAX){
            return String.format("Los puntos fríos no pueden ser menor que %d o mayor que %d",
                    Config.PUNTO_FRIO_MIN,Config.PUNTO_FRIO_MAX);
        }
        if (c.enfriamiento() < Config.ENFRIAMIENTO_MIN || c.enfriamiento()>Config.ENFRIAMIENTO_MAX){
            return String.format("El enfriamiento no puede ser menor que %d o mayor que %d",
                    Config.ENFRIAMIENTO_MIN,Config.ENFRIAMIENTO_MAX);
        }
        if (c.velocidad() < Config.VELOCIDAD_MIN || c.velocidad() >Config.VELOCIDAD_MAX){
            return String.format("La velocidad no puede ser menor que %d o mayor que %d",
                    Config.VELOCIDAD_MIN,Config.VELOCIDAD_MAX);
        }
        return null;
    }
}