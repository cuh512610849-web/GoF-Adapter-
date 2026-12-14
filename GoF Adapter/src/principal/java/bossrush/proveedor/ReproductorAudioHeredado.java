package bossrush.proveedor;

/**
 * Componente existente (simulado). Se trata como código de terceros: NO se modifica.
 * Trabaja con rutas de archivo, niveles enteros de 0 a 127 y códigos numéricos.
 */
public final class ReproductorAudioHeredado {

    public static final int CORRECTO = 0;
    public static final int NIVEL_FUERA_DE_RANGO = 1;
    public static final int FORMATO_NO_SOPORTADO = 2;

    private String ultimaRuta;
    private int ultimoNivel = -1;

    public int tocarArchivo(String rutaArchivo, int nivel) {
        if (nivel < 0 || nivel > 127) {
            return NIVEL_FUERA_DE_RANGO;
        }
        if (rutaArchivo == null || !rutaArchivo.endsWith(".wav")) {
            return FORMATO_NO_SOPORTADO;
        }
        ultimaRuta = rutaArchivo;
        ultimoNivel = nivel;
        System.out.println("  [Proveedor]   tocarArchivo(\"" + rutaArchivo + "\", " + nivel + ")");
        return CORRECTO;
    }

    public String obtenerUltimaRuta() {
        return ultimaRuta;
    }

    public int obtenerUltimoNivel() {
        return ultimoNivel;
    }
}
