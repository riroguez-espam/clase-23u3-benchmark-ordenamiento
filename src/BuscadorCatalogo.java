import java.util.Arrays;

public class BuscadorCatalogo {
    private final AlgoritmosOrdenamiento algoritmos = new AlgoritmosOrdenamiento();

    // TODO 3: Ordenar una copia del arreglo de codigos usando algoritmos.quickSort(copia)
    // y aplicar busqueda binaria iterativa para ubicar codigoObjetivo.
    // Retornar el indice en el arreglo ordenado, o -1 si no existe.
    public int ordenarYBuscar(int[] codigos, int codigoObjetivo) {
        int[] copia = Arrays.copyOf(codigos, codigos.length);
        algoritmos.quickSort(copia);
        return -1;
    }
}
