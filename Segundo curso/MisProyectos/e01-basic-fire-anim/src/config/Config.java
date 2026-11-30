package config;

// Parámetros del fuego que se pueden cambiar desde la ventana.
// Es un record: sus datos no cambian, para modificarlos se crea otro Config.
public record Config(int chispas, int puntosFrios, int enfriamiento) {
    // Límites de cada parámetro: los usan los sliders y la validación del Presenter
    public static final int CHISPAS_MIN = 0;
    public static final int CHISPAS_MAX = 100;
    public static final int PUNTO_FRIO_MIN = 0;
    public static final int PUNTO_FRIO_MAX = 100;
    public static final int ENFRIAMIENTO_MIN = 0;
    public static final int ENFRIAMIENTO_MAX = 10;
}
