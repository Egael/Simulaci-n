import java.util.ArrayList;
import java.util.List;

public class BenettonSLRApp {
    public static void main(String[] args) {
        // Carga del DataSet del Caso Benetton (x = Advertising, y = Sales)
        List<DataPoint> benettonDataset = new ArrayList<>();
        benettonDataset.add(new DataPoint(23, 651));
        benettonDataset.add(new DataPoint(26, 762));
        benettonDataset.add(new DataPoint(30, 856));
        benettonDataset.add(new DataPoint(34, 1063));
        benettonDataset.add(new DataPoint(43, 1190));
        benettonDataset.add(new DataPoint(48, 1298));
        benettonDataset.add(new DataPoint(52, 1421));
        benettonDataset.add(new DataPoint(57, 1440));
        benettonDataset.add(new DataPoint(58, 1518));

        SimpleLinearRegression model = new SimpleLinearRegression();
        model.fit(benettonDataset);

        System.out.println("====================================================");
        System.out.println("   SIMPLE LINEAR REGRESSION - CASO BENETTON");
        System.out.println("====================================================");
        System.out.printf("Beta 0 (Intercepto): %.6f%n", model.getBeta0());
        System.out.printf("Beta 1 (Pendiente):  %.6f%n", model.getBeta1());
        System.out.println("Modelo Predictivo:   " + model.getEquation());
        System.out.println("----------------------------------------------------");

        // Pruebas de predicción con nuevos valores de inversión en publicidad
        double[] testAdvertisingValues = {20.0, 40.0, 60.0};
        System.out.println("Predicciones de Ventas (Sales):");
        for (double adSpend : testAdvertisingValues) {
            System.out.printf("  Advertising = %5.1f M€  -->  Sales (ŷ) = %7.2f M€%n",
                    adSpend, model.predict(adSpend));
        }
        System.out.println("====================================================");
    }
}