import java.util.List;

public class DiscreteMaths {

    public static double sumX(List<DataPoint> data) {
        double total = 0.0;
        for (DataPoint point : data) {
            total += point.getX();
        }
        return total;
    }

    public static double sumY(List<DataPoint> data) {
        double total = 0.0;
        for (DataPoint point : data) {
            total += point.getY();
        }
        return total;
    }

    public static double sumXY(List<DataPoint> data) {
        double total = 0.0;
        for (DataPoint point : data) {
            total += point.getX() * point.getY();
        }
        return total;
    }

    public static double sumXSquared(List<DataPoint> data) {
        double total = 0.0;
        for (DataPoint point : data) {
            total += Math.pow(point.getX(), 2);
        }
        return total;
    }
}