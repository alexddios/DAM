package config;

// Los cuatro parámetros del fuego juntos y los límites de cada uno
public record Config(int chispas, int puntosFrios, int enfriamiento,int velocidad) {
    public static final int CHISPAS_MIN = 0;
    public static final int CHISPAS_MAX = 100;
    public static final int PUNTO_FRIO_MIN = 0;
    public static final int PUNTO_FRIO_MAX = 100;
    public static final int ENFRIAMIENTO_MIN = 0;
    public static final int ENFRIAMIENTO_MAX = 10;
    public static final int VELOCIDAD_MIN = 1;
    public static final int VELOCIDAD_MAX = 100;
}
