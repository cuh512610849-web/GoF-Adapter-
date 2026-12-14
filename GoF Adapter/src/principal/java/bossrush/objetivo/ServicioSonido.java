package bossrush.objetivo;

/** Interfaz objetivo: lo único que el cliente conoce sobre el audio. */
public interface ServicioSonido {

    /**
     * @param efecto  evento del juego que debe sonar
     * @param volumen valor entre 0.0 (silencio) y 1.0 (máximo)
     * @throws IllegalArgumentException si los datos no son válidos
     * @throws ExcepcionSonido          si no se pudo reproducir
     */
    void reproducir(EfectoSonido efecto, double volumen);
}
