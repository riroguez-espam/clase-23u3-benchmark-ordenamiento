import java.util.Arrays;

public class AlgoritmosOrdenamiento {
    public void bubbleSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            boolean huboCambio = false;
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    intercambiar(arr, j, j + 1);
                    huboCambio = true;
                }
            }
            if (!huboCambio) {
                break;
            }
        }
    }

    public void mergeSort(int[] arr) {
        if (arr.length <= 1) {
            return;
        }
        int medio = arr.length / 2;
        int[] izq = Arrays.copyOfRange(arr, 0, medio);
        int[] der = Arrays.copyOfRange(arr, medio, arr.length);
        mergeSort(izq);
        mergeSort(der);
        mezclar(arr, izq, der);
    }

    private void mezclar(int[] arr, int[] izq, int[] der) {
        int i = 0, j = 0, k = 0;
        while (i < izq.length && j < der.length) {
            arr[k++] = (izq[i] <= der[j]) ? izq[i++] : der[j++];
        }
        while (i < izq.length) arr[k++] = izq[i++];
        while (j < der.length) arr[k++] = der[j++];
    }

    public void quickSort(int[] arr) {
        if (arr.length > 1) {
            quickSortRango(arr, 0, arr.length - 1);
        }
    }

    private void quickSortRango(int[] arr, int izq, int der) {
        if (izq >= der) {
            return;
        }
        int medio = izq + (der - izq) / 2;
        intercambiar(arr, medio, der);
        int p = particionar(arr, izq, der);
        quickSortRango(arr, izq, p - 1);
        quickSortRango(arr, p + 1, der);
    }

    private int particionar(int[] arr, int izq, int der) {
        int pivote = arr[der];
        int i = izq - 1;
        for (int j = izq; j < der; j++) {
            if (arr[j] <= pivote) {
                i++;
                intercambiar(arr, i, j);
            }
        }
        intercambiar(arr, i + 1, der);
        return i + 1;
    }

    private void intercambiar(int[] arr, int a, int b) {
        if (a != b) {
            int tmp = arr[a];
            arr[a] = arr[b];
            arr[b] = tmp;
        }
    }
}
