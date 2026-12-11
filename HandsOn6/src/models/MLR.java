package models;

public class MLR {
    private double[][] features; // Matriz n x k sin columna de 1s
    private double[] y;
    private double[] betas;

    public void setDataset(double[][] features, double[] y) {
        this.features = features;
        this.y = y;
    }

    // Agrega columna inicial de 1s para el intercepto beta_0
    private double[][] buildDesignMatrix(double[][] rawX) {
        int n = rawX.length;
        int k = rawX[0].length;
        double[][] X = new double[n][k + 1];
        for (int i = 0; i < n; i++) {
            X[i][0] = 1.0;
            System.arraycopy(rawX[i], 0, X[i], 1, k);
        }
        return X;
    }

    public void fit() {
        double[][] X = buildDesignMatrix(features);
        this.betas = MatrixAlgebra.solveOLS(X, y);
    }

    public double predict(double[] xVars) {
        double yHat = betas[0];
        for (int j = 0; j < xVars.length; j++) {
            yHat += betas[j + 1] * xVars[j];
        }
        return yHat;
    }

    public double getRSquared() {
        double[] yPred = new double[y.length];
        for (int i = 0; i < features.length; i++) {
            yPred[i] = predict(features[i]);
        }
        return DiscreteMaths.calculateRSquared(y, yPred);
    }

    public String getEquation() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("y = %.4f", betas[0]));
        for (int j = 1; j < betas.length; j++) {
            String sign = betas[j] >= 0 ? " + " : " - ";
            sb.append(String.format("%s%.4fx_%d", sign, Math.abs(betas[j]), j));
        }
        sb.append("  (");
        for (int j = 0; j < betas.length; j++) {
            sb.append(String.format("beta_%d = %.4f%s", j, betas[j], j < betas.length - 1 ? ", " : ""));
        }
        sb.append(")");
        return sb.toString();
    }
}