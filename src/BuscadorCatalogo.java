import java.util.Arrays;

public class BuscadorCatalogo {
    private final AlgoritmosOrdenamiento algoritmos = new AlgoritmosOrdenamiento();

    // todo 3: Ordena una copia del arreglo con QuickSort y busca el código objetivo mediante búsqueda binaria iterativa.
    public int ordenarYBuscar(int[] codigos, int codigoObjetivo) {
        int[] copia = Arrays.copyOf(codigos, codigos.length);
        algoritmos.quickSort(copia);
        int izq = 0;
        int der = copia.length - 1;
        while (izq <= der) {
            int medio = izq + (der - izq) / 2;
            if (copia[medio] == codigoObjetivo) {
                return medio;
            } else if (copia[medio] < codigoObjetivo) {
                izq = medio + 1;
            } else {
                der = medio - 1;
            }
        }
        return -1;
    }
}
