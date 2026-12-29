import java.util.Arrays;

public class EjecutorBenchmark {
    private final AlgoritmosOrdenamiento algoritmos = new AlgoritmosOrdenamiento();

    // todo 1: Mide el tiempo de ejecución en ms del algoritmo elegido sobre una copia del arreglo sin alterar la entrada original.
    public double medirMs(int[] base, String algoritmo) {
        int[] copia = Arrays.copyOf(base, base.length);
        long inicio = System.nanoTime();
        if ("BUBBLE".equals(algoritmo)) {
            algoritmos.bubbleSort(copia);
        } else if ("MERGE".equals(algoritmo)) {
            algoritmos.mergeSort(copia);
        } else {
            algoritmos.quickSort(copia);
        }
        long fin = System.nanoTime();
        return (fin - inicio) / 1_000_000.0;
    }
}
