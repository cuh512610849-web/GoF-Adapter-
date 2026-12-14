package bossrush;

import bossrush.adaptador.AdaptadorAudio;
import bossrush.cliente.CombateJefe;
import bossrush.objetivo.EfectoSonido;
import bossrush.objetivo.ServicioSonido;
import bossrush.proveedor.ReproductorAudioHeredado;

import java.util.ArrayList;
import java.util.List;

/** Pruebas sin bibliotecas externas. Termina con código 1 si alguna falla. */
public class PruebaAdaptador {

    private static int total = 0;
    private static int fallidas = 0;

    public static void main(String[] args) {
        ReproductorAudioHeredado proveedor = new ReproductorAudioHeredado();
        ServicioSonido sonido = new AdaptadorAudio(proveedor);

        sonido.reproducir(EfectoSonido.GOLPE, 0.5);
        verificar("La ruta llega traducida", "sonidos/golpe.wav".equals(proveedor.obtenerUltimaRuta()));
        verificar("0.5 llega como 64", proveedor.obtenerUltimoNivel() == 64);

        sonido.reproducir(EfectoSonido.JEFE_APARECE, 0.0);
        verificar("0.0 llega como 0", proveedor.obtenerUltimoNivel() == 0);

        sonido.reproducir(EfectoSonido.JEFE_DERROTADO, 1.0);
        verificar("1.0 llega como 127", proveedor.obtenerUltimoNivel() == 127);

        for (double invalido : new double[] {-0.1, 1.1, Double.NaN}) {
            boolean rechazado = false;
            try {
                sonido.reproducir(EfectoSonido.GOLPE, invalido);
            } catch (IllegalArgumentException e) {
                rechazado = true;
            }
            verificar("Rechaza el volumen " + invalido, rechazado && proveedor.obtenerUltimoNivel() == 127);
        }

        // El cliente funciona con cualquier implementación de la interfaz objetivo.
        List<EfectoSonido> recibidos = new ArrayList<>();
        CombateJefe combate = new CombateJefe((efecto, volumen) -> recibidos.add(efecto), "Prueba", 10);
        combate.iniciar();
        combate.atacar(4);
        combate.atacar(20);
        combate.atacar(1);
        verificar("El cliente pide los efectos en orden", recibidos.equals(List.of(
                EfectoSonido.JEFE_APARECE, EfectoSonido.GOLPE, EfectoSonido.JEFE_DERROTADO)));
        verificar("La vida no baja de cero", combate.obtenerVida() == 0);

        System.out.println("Pruebas: " + total + " | Fallidas: " + fallidas);
        if (fallidas > 0) {
            System.exit(1);
        }
    }

    private static void verificar(String descripcion, boolean condicion) {
        total++;
        if (!condicion) {
            fallidas++;
        }
        System.out.println((condicion ? "[OK]    " : "[FALLA] ") + descripcion);
    }
}
