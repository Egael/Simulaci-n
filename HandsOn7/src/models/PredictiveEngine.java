package models;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class PredictiveEngine {

    private static double[] parseVector(String csv) {
        String[] parts = csv.split(",");
        double[] arr = new double[parts.length];
        for (int i = 0; i < parts.length; i++) {
            arr[i] = Double.parseDouble(parts[i].trim());
        }
        return arr;
    }

    public static String executeFromParams(Map<String, String> params) {
        double[] y = parseVector(params.get("Y"));
        int n = y.length;
        StringBuilder out = new StringBuilder();

        // Caso 1: Regresión Lineal Múltiple (detecta X1, X2, ...)
        if (params.containsKey("X1")) {
            List<double[]> cols = new ArrayList<>();
            int idx = 1;
            while (params.containsKey("X" + idx)) {
                cols.add(parseVector(params.get("X" + idx)));
                idx++;
            }
            int k = cols.size();
            double[][] X = new double[n][k + 1];
            for (int i = 0; i < n; i++) {
                X[i][0] = 1.0;
                for (int j = 0; j < k; j++) {
                    X[i][j + 1] = cols.get(j)[i];
                }
            }

            double[] betas = MatrixAlgebra.solveOLS(X, y);
            out.append("=== ENFOQUE: REGRESIÓN LINEAL MÚLTIPLE (MLR) ===\n");
            out.append(String.format("Ecuación: y = %.4f", betas[0]));
            for (int j = 1; j <= k; j++) {
                out.append(String.format(" %s %.4f*X%d", betas[j] >= 0 ? "+" : "-", Math.abs(betas[j]), j));
            }
            out.append("\n\n--- 5 Predicciones ---\n");

            // Genera 5 predicciones extrapolando incrementalmente desde el último punto
            for (int p = 1; p <= 5; p++) {
                double yHat = betas[0];
                StringBuilder inputDesc = new StringBuilder();
                for (int j = 0; j < k; j++) {
                    double[] col = cols.get(j);
                    double step = (col.length > 1) ? (col[col.length - 1] - col[col.length - 2]) : 1.0;
                    if (step == 0) step = 1.0;
                    double xNext = col[col.length - 1] + p * step;
                    yHat += betas[j + 1] * xNext;
                    inputDesc.append(String.format("X%d=%.2f%s", j + 1, xNext, j < k - 1 ? ", " : ""));
                }
                out.append(String.format("Predicción %d (%s) -> y_hat = %.4f\n", p, inputDesc, yHat));
            }
            return out.toString();
        }

        // Caso 2: Regresión Polinomial (detecta X y grado)
        if (params.containsKey("X") && params.containsKey("grado")) {
            double[] x = parseVector(params.get("X"));
            int degree = Integer.parseInt(params.get("grado").trim());
            double[][] X = new double[n][degree + 1];
            for (int i = 0; i < n; i++) {
                for (int j = 0; j <= degree; j++) {
                    X[i][j] = Math.pow(x[i], j);
                }
            }

            double[] betas = MatrixAlgebra.solveOLS(X, y);
            out.append(String.format("=== ENFOQUE: REGRESIÓN POLINOMIAL (PR Grado %d) ===\n", degree));
            out.append(String.format("Ecuación: y = %.4f", betas[0]));
            for (int j = 1; j <= degree; j++) {
                out.append(String.format(" %s %.4f*X^%d", betas[j] >= 0 ? "+" : "-", Math.abs(betas[j]), j));
            }
            out.append("\n\n--- 5 Predicciones ---\n");

            double step = (x.length > 1) ? (x[x.length - 1] - x[x.length - 2]) : 1.0;
            if (step == 0) step = 1.0;
            for (int p = 1; p <= 5; p++) {
                double xNext = x[x.length - 1] + p * step;
                double yHat = 0.0;
                for (int j = 0; j <= degree; j++) {
                    yHat += betas[j] * Math.pow(xNext, j);
                }
                out.append(String.format("Predicción %d (X = %.2f) -> y_hat = %.4f\n", p, xNext, yHat));
            }
            return out.toString();
        }

        // Caso 3: Regresión Lineal Simple (detecta X e Y)
        double[] x = parseVector(params.get("X"));
        double[][] X = new double[n][2];
        for (int i = 0; i < n; i++) {
            X[i][0] = 1.0;
            X[i][1] = x[i];
        }
        double[] betas = MatrixAlgebra.solveOLS(X, y);
        out.append("=== ENFOQUE: REGRESIÓN LINEAL SIMPLE (SLR) ===\n");
        out.append(String.format("Ecuación: y = %.4f %s %.4f*X\n",
                betas[0], betas[1] >= 0 ? "+" : "-", Math.abs(betas[1])));
        out.append("\n--- 5 Predicciones ---\n");

        double step = (x.length > 1) ? (x[x.length - 1] - x[x.length - 2]) : 1.0;
        if (step == 0) step = 1.0;
        for (int p = 1; p <= 5; p++) {
            double xNext = x[x.length - 1] + p * step;
            double yHat = betas[0] + betas[1] * xNext;
            out.append(String.format("Predicción %d (X = %.2f) -> y_hat = %.4f\n", p, xNext, yHat));
        }
        return out.toString();
    }
}