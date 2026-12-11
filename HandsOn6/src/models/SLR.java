package models;

public class SLR {
    private double[] x;
    private double[] y;
    private double beta0;
    private double beta1;

    public void setDataset(double[] x, double[] y) {
        this.x = x;
        this.y = y;
    }

    public void fit() {
        int n = x.length;
        double sumX = DiscreteMaths.sum(x);
        double sumY = DiscreteMaths.sum(y);
        double sumXY = DiscreteMaths.sumProduct(x, y);
        double sumX2 = DiscreteMaths.sumSquared(x);

        this.beta1 = (n * sumXY - sumX * sumY) / (n * sumX2 - sumX * sumX);
        this.beta0 = (sumY - this.beta1 * sumX) / n;
    }

    public double predict(double xVal) {
        return beta0 + beta1 * xVal;
    }

    public double getRSquared() {
        double[] yPred = new double[y.length];
        for (int i = 0; i < x.length; i++) {
            yPred[i] = predict(x[i]);
        }
        return DiscreteMaths.calculateRSquared(y, yPred);
    }

    public String getEquation() {
        return String.format("y = %.4f + %.4fx  (beta_0 = %.4f, beta_1 = %.4f)",
                beta0, beta1, beta0, beta1);
    }
}