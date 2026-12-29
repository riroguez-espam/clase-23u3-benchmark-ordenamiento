import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        GeneradorDatos generador = new GeneradorDatos();
        EjecutorBenchmark ejecutor = new EjecutorBenchmark();
        AnalizadorTiempos analizador = new AnalizadorTiempos();
        BuscadorCatalogo buscador = new BuscadorCatalogo();

        int[] tamanos = {1000, 3000, 6000};
        for (int n : tamanos) {
            int[] datos = generador.aleatorio(n);
            double tB = ejecutor.medirMs(datos, "BUBBLE");
            double tM = ejecutor.medirMs(datos, "MERGE");
            double tQ = ejecutor.medirMs(datos, "QUICK");
            double speedup = analizador.calcularSpeedup(tB, tQ);
            String ganador = analizador.algoritmoMasRapido(tB, tM, tQ);
            System.out.printf(
                Locale.US,
                "Aleatorio n=%d | B=%.3fms M=%.3fms Q=%.3fms | speedup=%.2fx | ganador=%s%n",
                n, tB, tM, tQ, speedup, ganador
            );
        }

        int[] ordenado = generador.ordenado(6000);
        System.out.printf(
            Locale.US,
            "Ordenado  n=6000 | B=%.3fms M=%.3fms Q=%.3fms | ganador=%s%n",
            ejecutor.medirMs(ordenado, "BUBBLE"),
            ejecutor.medirMs(ordenado, "MERGE"),
            ejecutor.medirMs(ordenado, "QUICK"),
            analizador.algoritmoMasRapido(
                ejecutor.medirMs(ordenado, "BUBBLE"),
                ejecutor.medirMs(ordenado, "MERGE"),
                ejecutor.medirMs(ordenado, "QUICK")
            )
        );

        int[] codigos = {504, 102, 308, 205, 410, 150, 720};
        System.out.println("Buscar 308 -> idx=" + buscador.ordenarYBuscar(codigos, 308));
        System.out.println("Buscar 999 -> idx=" + buscador.ordenarYBuscar(codigos, 999));
    }
}
