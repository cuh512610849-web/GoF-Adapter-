package bossrush.objetivo;

/** Error de audio expresado en términos del juego. */
public class ExcepcionSonido extends RuntimeException {
    public ExcepcionSonido(String mensaje) {
        super(mensaje);
    }
}
