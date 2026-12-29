public class AnalizadorTiempos {
    // TODO 2: Calcula el factor de aceleración (speedup) evitando división por cero y determina el algoritmo más rápido.
    public double calcularSpeedup(double tiempoLento, double tiempoRapido) {
        if (tiempoRapido <= 0.0) {
            return 0.0;
        }
        return tiempoLento / tiempoRapido;
    }

    public String algoritmoMasRapido(double tBubble, double tMerge, double tQuick) {
        if (tBubble <= tMerge && tBubble <= tQuick) {
            return "Bubble";
        } else if (tMerge <= tQuick) {
            return "Merge";
        }
        return "Quick";
    }
}
