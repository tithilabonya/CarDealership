public interface VehicleInterface {
    void applyDiscount(int percentage);
    int getFinalPrice();
    double averageKmPerYear();
    @Override
    String toString();
}