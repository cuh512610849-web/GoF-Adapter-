# Boss Rush: patrón Adapter para el audio

## Problema y caso de uso
Durante un combate contra un jefe, el juego debe reproducir un sonido cuando el jefe aparece, recibe un golpe o es derrotado. Ya existe un componente de audio, pero su interfaz no coincide con la que necesita el juego y no se debe modificar.

`ReproductorAudioHeredado` es un componente **simulado**: imprime la llamada en consola en lugar de emitir sonido, y se trata como código de terceros.

**Caso de uso: golpear al jefe**
1. El jugador ataca.
2. `CombateJefe` descuenta la vida y pide el efecto `GOLPE` a `ServicioSonido`.
3. `AdaptadorAudio` traduce la solicitud y llama al reproductor existente.
4. Si el reproductor devuelve un error, el adaptador lanza `ExcepcionSonido`.

## Patrón aplicado: Adapter (adaptador de objetos)

### Incompatibilidad resuelta
| Aspecto | El cliente necesita | El proveedor ofrece |
|---|---|---|
| Método | `reproducir(...)` | `tocarArchivo(...)` |
| Sonido | evento `EfectoSonido` | ruta de un archivo `.wav` |
| Volumen | `double` de 0.0 a 1.0 | `int` de 0 a 127 |
| Errores | excepción | código numérico |

### Responsabilidades
| Rol | Clase | Responsabilidad |
|---|---|---|
| Cliente | `CombateJefe` | Reglas del combate; decide qué efecto suena. Solo conoce la interfaz objetivo. |
| Objetivo | `ServicioSonido` | Contrato de audio expresado en términos del juego. |
| Adaptador | `AdaptadorAudio` | Recibe el proveedor, valida, traduce parámetros y errores, y delega. |
| Proveedor | `ReproductorAudioHeredado` | Reproduce archivos con su propia interfaz. No conoce el juego. |

`Principal` es el único punto que conoce las clases concretas para conectarlas.

### Limitación principal
La capa de adaptación agrega indirección y código que mantener: si cambia el proveedor o se agrega un efecto, hay que actualizar el adaptador. Además, hay pérdida de precisión (el volumen se redondea a 128 niveles) y el adaptador no puede ofrecer funciones que el proveedor no tenga.

## Estructura de carpetas
```
├── src/principal/java/bossrush/
│   ├── cliente/        CombateJefe
│   ├── objetivo/       ServicioSonido, EfectoSonido, ExcepcionSonido
│   ├── adaptador/      AdaptadorAudio
│   ├── proveedor/      ReproductorAudioHeredado
│   └── Principal.java
├── src/prueba/java/bossrush/PruebaAdaptador.java
├── docs/
│   ├── flujo_agentico.md
│   ├── infografia_patron.png
│   └── uml/            diagrama_clases.svg, diagrama_secuencia.svg
├── ejecutar.sh
└── ejecutar.bat
```

## Requisitos
JDK 17 o superior (`java` y `javac` disponibles en el PATH). No hay dependencias externas.

## Ejecución
Windows (CMD o PowerShell):
```
.\ejecutar.bat
```
Linux o macOS:
```
bash ejecutar.sh
```
Ambos compilan, ejecutan la demostración y corren las pruebas.

## Demostración
```
  [Cliente]     reproducir(GOLPE, 0.5)
  [Adaptador]   GOLPE -> sonidos/golpe.wav | volumen 0.5 -> nivel 64
  [Proveedor]   tocarArchivo("sonidos/golpe.wav", 64)
```
Las pruebas comprueban que la ruta y el nivel lleguen al proveedor, que los volúmenes inválidos se rechacen y que el cliente funcione con cualquier implementación de `ServicioSonido`.

## Diagramas
![Clases](docs/uml/diagrama_clases.svg)
![Secuencia](docs/uml/diagrama_secuencia.svg)
