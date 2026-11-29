public class Vehicle implements VehicleInterface, Comparable<Vehicle> {
    protected String brand;
    protected String model;
    protected double basePrice;
    protected int age;
    protected double km;
    protected FuelType fuelType;

    public Vehicle(String brand, String model, double basePrice, int age, double km, FuelType fuelType) {
        this.brand = brand;
        this.model = model;
        this.basePrice = basePrice;
        this.age = age;
        this.km = km;
        this.fuelType = fuelType;
    }

    @Override
    public void applyDiscount(int percentage) {
        if (percentage > 0 && percentage <= 100) {
            this.basePrice -= this.basePrice * (percentage / 100.0);
        }
    }

    @Override
    public int getFinalPrice() {
        double price = basePrice - (age * 150000.0);
        if (price < 200000.0) {
            price = 200000.0;
        }

        switch (fuelType) {
            case HYBRID:
                price *= 1.15;
                break;
            case DIESEL:
                price *= 1.05;
                break;
            case PETROL:
            default:
                break;
        }
        return (int) Math.round(price);
    }

    @Override
    public double averageKmPerYear() {
        if (age == 0) {
            return km;
        }
        return km / age;
    }

    @Override
    public int compareTo(Vehicle other) {
        int priceComparison = Integer.compare(this.getFinalPrice(), other.getFinalPrice());
        if (priceComparison != 0) {
            return priceComparison;
        }
        // Tie-breaker to prevent TreeSet from discarding different vehicles with the exact same price
        int brandComparison = this.brand.compareTo(other.brand);
        if (brandComparison != 0) {
            return brandComparison;
        }
        return this.model.compareTo(other.model);
    }

    @Override
    public String toString() {
        String fullName = (model == null || model.isEmpty()) ? brand : brand + " " + model;
        return String.format("%s | Fuel: %s | Age: %d yrs | Odometer: %.0f km (%.1f km/yr) | Final Price: %,d",
                fullName, fuelType, age, km, averageKmPerYear(), getFinalPrice());
    }

    // Getters and Setters
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public double getBasePrice() { return basePrice; }
    public void setBasePrice(double basePrice) { this.basePrice = basePrice; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public double getKm() { return km; }
    public void setKm(double km) { this.km = km; }

    public FuelType getFuelType() { return fuelType; }
    public void setFuelType(FuelType fuelType) { this.fuelType = fuelType; }
}