package bossrush.adaptador;

import bossrush.objetivo.EfectoSonido;
import bossrush.objetivo.ExcepcionSonido;
import bossrush.objetivo.ServicioSonido;
import bossrush.proveedor.ReproductorAudioHeredado;

import java.util.Objects;

/** Adaptador de objetos: implementa la interfaz objetivo y delega en el componente existente. */
public class AdaptadorAudio implements ServicioSonido {

    private static final int NIVEL_MAXIMO = 127;

    private final ReproductorAudioHeredado reproductor;

    public AdaptadorAudio(ReproductorAudioHeredado reproductor) {
        this.reproductor = Objects.requireNonNull(reproductor, "El reproductor es obligatorio");
    }

    @Override
    public void reproducir(EfectoSonido efecto, double volumen) {
        Objects.requireNonNull(efecto, "El efecto es obligatorio");
        String ruta = traducirRuta(efecto);
        int nivel = traducirVolumen(volumen);

        System.out.println("  [Adaptador]   " + efecto + " -> " + ruta + " | volumen " + volumen + " -> nivel " + nivel);

        int codigo = reproductor.tocarArchivo(ruta, nivel);
        if (codigo != ReproductorAudioHeredado.CORRECTO) {
            throw new ExcepcionSonido("No se pudo reproducir " + efecto + " (código " + codigo + ")");
        }
    }

    /** El switch obliga a definir una ruta cada vez que se agregue un efecto. */
    private String traducirRuta(EfectoSonido efecto) {
        return switch (efecto) {
            case JEFE_APARECE -> "sonidos/jefe_aparece.wav";
            case GOLPE -> "sonidos/golpe.wav";
            case JEFE_DERROTADO -> "sonidos/jefe_derrotado.wav";
        };
    }

    /** Convierte la escala 0.0–1.0 del juego a la escala 0–127 del proveedor. */
    private int traducirVolumen(double volumen) {
        if (Double.isNaN(volumen) || volumen < 0.0 || volumen > 1.0) {
            throw new IllegalArgumentException("El volumen debe estar entre 0.0 y 1.0: " + volumen);
        }
        return (int) Math.round(volumen * NIVEL_MAXIMO);
    }
}
