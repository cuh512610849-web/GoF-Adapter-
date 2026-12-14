package bossrush;

import bossrush.adaptador.AdaptadorAudio;
import bossrush.cliente.CombateJefe;
import bossrush.objetivo.ServicioSonido;
import bossrush.proveedor.ReproductorAudioHeredado;

/** Punto de composición: único lugar donde se conectan las clases concretas. */
public class Principal {
    public static void main(String[] args) {
        ServicioSonido sonido = new AdaptadorAudio(new ReproductorAudioHeredado());
        CombateJefe combate = new CombateJefe(sonido, "Gólem de Piedra", 100);

        System.out.println("=== Boss Rush: demostración del patrón Adapter ===");
        combate.iniciar();
        combate.atacar(60);
        combate.atacar(40);
        System.out.println("=== Combate terminado ===");
    }
}
