# Guia de Trabajo Autonomo (TA — 1.0h) — Benchmarks y Ordenamiento + Busqueda (EDA Sesion 23)

**Asignatura:** Estructuras de Datos y Algoritmos (`CDS-0202`) — Unidad 3, Semana 12  
**Fecha:** Martes 29 de diciembre de 2026 (`17:00 – 20:00` • 3 horas)  
**Docente:** Ing. Luiggi Alexander Jalca Saltos

---

## Parte 1 — Guia Visual y 2 Ejercicios de Preguntas (Responder en el informe)

### Tabla guia resuelta — Tiempos empiricos de referencia (solo referencia)
Esta tabla **ya esta resuelta como guia visual** (valores ilustrativos en ms; no es necesario llenarla ni copiarla):

| Tamano `n` (aleatorio) | BubbleSort (optimizado) | MergeSort | QuickSort (pivote central) | Factor `Bubble / Quick` |
| :-: | :-: | :-: | :-: | :-: |
| `1 000` | `1.45 ms` | `0.18 ms` | `0.12 ms` | `12.1x` |
| `5 000` | `38.20 ms` | `0.95 ms` | `0.62 ms` | `61.6x` |
| `20 000` | `610.50 ms` | `4.10 ms` | `2.85 ms` | `214.2x` |

### Ejercicio 1 — Interpretacion de Tiempos Empiricos (3 preguntas)
Observando la tabla guia anterior y tu ejecucion en consola, responde en la **Seccion 2** de tu informe:
1. ¿Por que el tiempo de BubbleSort se multiplica mucho mas rapido que el de MergeSort y QuickSort cuando `n` crece?
2. ¿Por que conviene ordenar siempre sobre una **copia** del arreglo al comparar dos algoritmos en un benchmark?
3. Si los datos ya llegan **ordenados**, ¿por que BubbleSort optimizado termina casi de inmediato?

### Ejercicio 2 — Ordenamiento y Busqueda Aplicada (4 preguntas)
Responde de forma breve y clara en la **Seccion 2** de tu informe:
1. ¿Cuando resulta rentable ordenar un arreglo una vez para luego ejecutar busquedas binarias repetidas?
2. ¿Que condicion obligatoria debe cumplirse antes de ejecutar una busqueda binaria?
3. ¿Por que una sola ejecucion de benchmark puede verse afectada por factores externos del equipo?
4. ¿Que diferencia practica observas entre el comportamiento teorico (`Big-O`) y el tiempo medido en milisegundos?

---

## Parte 2 — Practica en Java (`3 TODO`)

Completa los **3 bloques `TODO`** en `src/`:
1. **`TODO 1` (`src/EjecutorBenchmark.java`):** medir el tiempo en milisegundos con `System.nanoTime()` sobre una copia del arreglo.
2. **`TODO 2` (`src/AnalizadorTiempos.java`):** calcular `speedup` (protegiendo division por cero) y determinar el algoritmo mas rapido.
3. **`TODO 3` (`src/BuscadorCatalogo.java`):** ordenar con `quickSort` y buscar el codigo objetivo mediante busqueda binaria iterativa.

Compila y ejecuta despues de cada `TODO`:
```bash
javac -d out src/*.java
java -cp out Main
```

---

## Parte 3 — Informe PDF y Flujo Completo de GitHub (3 horas)

Descarga **`Plantilla_Informe_Practica_Con_IA_ESPAM.docx`** (adjunta en Moodle), completala y exportala a **PDF** (`Apellido_Nombre_Taller_S23_EDA.pdf`) respetando sus 5 secciones:
- **Seccion 1:** Objetivo de la practica.
- **Seccion 2:** Respuestas a los **2 ejercicios de preguntas** (Parte 1).
- **Seccion 3:** Capturas de pantalla de la ejecucion del benchmark y del buscador en consola.
- **Seccion 4 (`4.1`–`4.6`):** Declaracion etica y uso de IA (ESPAM MFL).
- **Seccion 5 (`5.1`–`5.3`):** Conclusiones, recomendaciones y enlace a tu **repositorio publico de GitHub**.

### Flujo completo de GitHub (sesion de 3 horas)
Entrega **exclusivamente mediante repositorio publico en GitHub**:
1. Crea un **Issue** por cada `TODO` (`TODO 1`, `TODO 2`, `TODO 3`).
2. Crea una **rama** independiente desde `main` para cada `TODO` (ej. `feat/todo1-benchmark-tiempo`).
3. Haz `commit` claros y envia la rama (`git push`).
4. Abre un **Pull Request** hacia `main`, revisa y haz *merge*.
5. Pega en Moodle el enlace de tu repositorio publico y sube tu informe PDF.

**Plazo de entrega en Moodle:** `Domingo 03/01/2027 — 23:59`.
