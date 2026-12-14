package bossrush.cliente;

import bossrush.objetivo.EfectoSonido;
import bossrush.objetivo.ServicioSonido;

import java.util.Objects;

/** Cliente: lógica del combate. Solo depende de la interfaz ServicioSonido. */
public class CombateJefe {

    private final ServicioSonido sonido;
    private final String nombreJefe;
    private int vida;

    public CombateJefe(ServicioSonido sonido, String nombreJefe, int vidaInicial) {
        this.sonido = Objects.requireNonNull(sonido, "El servicio de sonido es obligatorio");
        if (vidaInicial <= 0) {
            throw new IllegalArgumentException("La vida inicial debe ser positiva");
        }
        this.nombreJefe = Objects.requireNonNull(nombreJefe, "El nombre es obligatorio");
        this.vida = vidaInicial;
    }

    public void iniciar() {
        System.out.println("¡Aparece " + nombreJefe + "! Vida: " + vida);
        emitir(EfectoSonido.JEFE_APARECE, 1.0);
    }

    public void atacar(int danio) {
        if (danio <= 0) {
            throw new IllegalArgumentException("El daño debe ser positivo");
        }
        if (vida == 0) {
            System.out.println(nombreJefe + " ya fue derrotado.");
            return;
        }
        vida = Math.max(0, vida - danio);
        System.out.println("Atacas a " + nombreJefe + " (-" + danio + "). Vida: " + vida);

        if (vida == 0) {
            emitir(EfectoSonido.JEFE_DERROTADO, 0.8);
        } else {
            emitir(EfectoSonido.GOLPE, 0.5);
        }
    }

    public int obtenerVida() {
        return vida;
    }

    private void emitir(EfectoSonido efecto, double volumen) {
        System.out.println("  [Cliente]     reproducir(" + efecto + ", " + volumen + ")");
        sonido.reproducir(efecto, volumen);
    }
}
