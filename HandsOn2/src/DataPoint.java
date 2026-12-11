public class DataPoint {
    private final double x; // Variable independiente: Advertising
    private final double y; // Variable dependiente: Sales

    public DataPoint(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
}
