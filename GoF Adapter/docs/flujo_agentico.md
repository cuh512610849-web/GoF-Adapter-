# Flujo de trabajo asistido

## Objetivo
Construir un caso de uso en Java que aplique el patrón Adapter a un proyecto boss rush, con código, pruebas y documentación.

## Entradas
- Enunciado de la tarea y criterios de aceptación.
- Contexto del proyecto: juego de tipo boss rush.

## Agentes y herramientas
| Herramienta | Uso |
|---|---|
| Claude (asistente de IA, chat) | Propuso el caso de uso y generó código, documentación, diagramas e infografía. |
| JDK 21 | Compilación y ejecución en el entorno del asistente. |
| Python | Generación de los archivos SVG. |
| rsvg-convert | Exportación de la infografía a PNG y revisión visual. |

## Pasos
1. Análisis del enunciado y los criterios.
2. Elección del caso de uso: audio del combate.
3. Implementación de objetivo, proveedor, adaptador y cliente.
4. Compilación y 9 pruebas automáticas (0 fallidas en el entorno del asistente).
5. Generación de UML, infografía y documentación.
6. Validación humana del equipo (ver abajo).

## Archivos generados
`src/`, `README.md`, `docs/flujo_agentico.md`, `docs/uml/*.svg`, `docs/infografia_patron.png`, `ejecutar.sh`, `ejecutar.bat`, `.gitignore`.

## Validación humana
Completar después de revisar; marcar solo lo que realmente se hizo.

- [ ] Ejecutamos el programa y las pruebas en nuestro equipo.
- [ ] Comprobamos que `CombateJefe` no importa al proveedor ni al adaptador.
- [ ] Comparamos los diagramas con el código.
- [ ] Revisamos y ajustamos la infografía.
- [ ] Cada integrante puede explicar el patrón.

Integrantes que revisaron: ____________
Fecha: ____________
Cambios realizados por el equipo: ____________
