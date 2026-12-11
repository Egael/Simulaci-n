package models;

public class PR {
    private double[] x;
    private double[] y;
    private int degree;
    private double[] betas;

    public PR(int degree) {
        this.degree = degree;
    }

    public void setDataset(double[] x, double[] y) {
        this.x = x;
        this.y = y;
    }

    // Construye matriz de Vandermonde [1, x, x^2, ..., x^degree]
    private double[][] buildDesignMatrix(double[] xInput) {
        int n = xInput.length;
        double[][] X = new double[n][degree + 1];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= degree; j++) {
                X[i][j] = Math.pow(xInput[i], j);
            }
        }
        return X;
    }

    public void fit() {
        double[][] X = buildDesignMatrix(x);
        this.betas = MatrixAlgebra.solveOLS(X, y);
    }

    public double predict(double xVal) {
        double yHat = 0.0;
        for (int j = 0; j <= degree; j++) {
            yHat += betas[j] * Math.pow(xVal, j);
        }
        return yHat;
    }

    public double getRSquared() {
        double[] yPred = new double[y.length];
        for (int i = 0; i < x.length; i++) {
            yPred[i] = predict(x[i]);
        }
        return DiscreteMaths.calculateRSquared(y, yPred);
    }

    public String getEquation() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("y = %.4f", betas[0]));
        for (int j = 1; j <= degree; j++) {
            String sign = betas[j] >= 0 ? " + " : " - ";
            sb.append(String.format("%s%.4fx^%d", sign, Math.abs(betas[j]), j));
        }
        sb.append("  (");
        for (int j = 0; j <= degree; j++) {
            sb.append(String.format("beta_%d = %.4f%s", j, betas[j], j < degree ? ", " : ""));
        }
        sb.append(")");
        return sb.toString();
    }
}