import java.util.Random;

public class GeneradorDatos {
    private static final long SEMILLA_FIJA = 42L;

    public int[] aleatorio(int n) {
        Random rng = new Random(SEMILLA_FIJA);
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = rng.nextInt(n * 10);
        }
        return arr;
    }

    public int[] ordenado(int n) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = i + 1;
        }
        return arr;
    }
}
