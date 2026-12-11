import java.util.List;

public class SimpleLinearRegression {
    private double beta0; // Intercepto
    private double beta1; // Pendiente
    private boolean isTrained;

    public SimpleLinearRegression() {
        this.beta0 = 0.0;
        this.beta1 = 0.0;
        this.isTrained = false;
    }

    public void fit(List<DataPoint> dataset) {
        if (dataset == null || dataset.size() < 2) {
            throw new IllegalArgumentException("El DataSet debe contener al menos 2 observaciones.");
        }

        int n = dataset.size();
        double sumX = DiscreteMaths.sumX(dataset);
        double sumY = DiscreteMaths.sumY(dataset);
        double sumXY = DiscreteMaths.sumXY(dataset);
        double sumX2 = DiscreteMaths.sumXSquared(dataset);

        double numerator = (n * sumXY) - (sumX * sumY);
        double denominator = (n * sumX2) - Math.pow(sumX, 2);

        if (denominator == 0) {
            throw new ArithmeticException("División por cero: la varianza de X es nula.");
        }

        this.beta1 = numerator / denominator;
        this.beta0 = (sumY - (this.beta1 * sumX)) / n;
        this.isTrained = true;
    }

    /**
     * Calcula el valor estimado y_hat para una entrada x dada.
     */
    public double predict(double x) {
        if (!isTrained) {
            throw new IllegalStateException("El modelo debe ser entrenado antes de realizar predicciones.");
        }
        return beta0 + (beta1 * x);
    }

    public double getBeta0() {
        return beta0;
    }

    public double getBeta1() {
        return beta1;
    }

    public String getEquation() {
        return String.format("ŷ = %.4f + %.4fx", beta0, beta1);
    }
}