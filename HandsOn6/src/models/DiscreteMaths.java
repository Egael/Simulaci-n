package models;

public class DiscreteMaths {
    public static double sum(double[] values) {
        double total = 0.0;
        for (double v : values) {
            total += v;
        }
        return total;
    }

    public static double sumProduct(double[] x, double[] y) {
        double total = 0.0;
        for (int i = 0; i < x.length; i++) {
            total += x[i] * y[i];
        }
        return total;
    }

    public static double sumSquared(double[] x) {
        double total = 0.0;
        for (double v : x) {
            total += v * v;
        }
        return total;
    }

    public static double mean(double[] values) {
        return sum(values) / values.length;
    }

    public static double calculateRSquared(double[] yActual, double[] yPredicted) {
        double yMean = mean(yActual);
        double ssRes = 0.0;
        double ssTot = 0.0; 

        for (int i = 0; i < yActual.length; i++) {
            ssRes += Math.pow(yActual[i] - yPredicted[i], 2);
            ssTot += Math.pow(yActual[i] - yMean, 2);
        }
        return 1.0 - (ssRes / ssTot);
    }
}