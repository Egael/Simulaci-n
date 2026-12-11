package models;

import java.util.Map;
import java.util.Random;

public class StochasticEngine {

    public static String executeInverseTransform(Map<String, String> params) {
        int n = Integer.parseInt(params.get("N").trim());
        double a = Double.parseDouble(params.get("a").trim());
        double b = Double.parseDouble(params.get("b").trim());
        double tMax = Double.parseDouble(params.get("T_max").trim());

        Random rand = new Random();
        int failures = 0;
        double sumTimes = 0.0;

        for (int i = 0; i < n; i++) {
            double r = rand.nextDouble(); // U(0, 1)
            double tSimulated = a + (b - a) * r; // Transformada Inversa X = F^-1(R)
            sumTimes += tSimulated;
            if (tSimulated > tMax) {
                failures++;
            }
        }

        double pFalla = ((double) failures / n) * 100.0;
        double meanTime = sumTimes / n;

        return String.format(
            "=== ENFOQUE: ESTOCÁSTICO (TRANSFORMADA INVERSA - RIESGO SLA) ===\n" +
            "Parámetros: N = %d ensayos | Intervalo [a=%.2f, b=%.2f] | Umbral T_max = %.2f\n" +
            "Tiempo promedio simulado: %.4f s\n" +
            "Ensayos que excedieron SLA (T > T_max): %d de %d\n" +
            "Resultado Final -> Probabilidad de falla P_falla = %.2f%%\n",
            n, a, b, tMax, meanTime, failures, n, pFalla
        );
    }
}