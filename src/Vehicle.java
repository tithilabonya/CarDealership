import java.util.logging.Logger;

/**
 * Represents a standard vehicle in the dealership inventory.
 * Implements {@link VehicleInterface} for pricing and mileage analytics, and
 * {@link Comparable} for ascending sorting by final selling price.
 */
public class Vehicle implements VehicleInterface, Comparable<Vehicle> {
    private static final Logger LOGGER = AppLogger.getLogger();

    protected String brand;
    protected String model;
    protected double basePrice;
    protected int age;
    protected double km;
    protected FuelType fuelType;

    /**
     * Constructs a new {@code Vehicle} with all required attributes.
     *
     * @param brand     the manufacturer brand name
     * @param model     the model designation
     * @param basePrice the initial baseline purchase price
     * @param age       the vehicle's age in years
     * @param km        the odometer reading in kilometers
     * @param fuelType  the {@link FuelType} used by the vehicle
     */
    public Vehicle(String brand, String model, double basePrice, int age, double km, FuelType fuelType) {
        this.brand = brand;
        this.model = model;
        this.basePrice = basePrice;
        this.age = age;
        this.km = km;
        this.fuelType = fuelType;
        LOGGER.info("Created Vehicle instance: " + brand + " " + model);
    }

    /**
     * Applies a percentage discount to the vehicle's {@code basePrice}.
     *
     * @param percentage the discount percentage to subtract (must be between 1 and 100)
     */
    @Override
    public void applyDiscount(int percentage) {
        LOGGER.info("Method applyDiscount(" + percentage + ") called on " + brand + " " + model);
        if (percentage > 0 && percentage <= 100) {
            this.basePrice -= this.basePrice * (percentage / 100.0);
        }
    }

    /**
     * Computes the final selling price using age depreciation (150,000 per year),
     * a minimum floor of 200,000, and fuel-type multipliers (+15% for HYBRID, +5% for DIESEL).
     *
     * @return the rounded final selling price
     */
    @Override
    public int getFinalPrice() {
        LOGGER.info("Method getFinalPrice() called for " + brand + " " + model);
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

    /**
     * Computes average annual distance driven ({@code km / age}).
     * Returns total {@code km} if {@code age} is 0.
     *
     * @return average kilometers driven per year
     */
    @Override
    public double averageKmPerYear() {
        LOGGER.info("Method averageKmPerYear() called for " + brand + " " + model);
        if (age == 0) {
            return km;
        }
        return km / age;
    }

    /**
     * Compares this vehicle to another vehicle in ascending order of final price,
     * using brand and model as tie-breakers.
     *
     * @param other the other {@link Vehicle} to compare to
     * @return a negative integer, zero, or a positive integer as this vehicle is less than,
     *         equal to, or greater than the specified vehicle
     */
    @Override
    public int compareTo(Vehicle other) {
        LOGGER.info("Method compareTo() called comparing " + this.brand + " with " + other.brand);
        int priceComparison = Integer.compare(this.getFinalPrice(), other.getFinalPrice());
        if (priceComparison != 0) {
            return priceComparison;
        }
        int brandComparison = this.brand.compareTo(other.brand);
        if (brandComparison != 0) {
            return brandComparison;
        }
        return this.model.compareTo(other.model);
    }

    /**
     * Returns a formatted summary of the vehicle's properties, average annual mileage, and final price.
     *
     * @return formatted vehicle state string
     */
    @Override
    public String toString() {
        LOGGER.info("Method toString() called for " + brand + " " + model);
        String fullName = (model == null || model.isEmpty()) ? brand : brand + " " + model;
        return String.format("%s | Fuel: %s | Age: %d yrs | Odometer: %.0f km (%.1f km/yr) | Final Price: %,d",
                fullName, fuelType, age, km, averageKmPerYear(), getFinalPrice());
    }

    /**
     * Returns the brand of the vehicle.
     *
     * @return the brand name
     */
    public String getBrand() {
        LOGGER.info("Method getBrand() called");
        return brand;
    }

    /**
     * Sets the brand of the vehicle.
     *
     * @param brand the new brand name
     */
    public void setBrand(String brand) {
        LOGGER.info("Method setBrand(" + brand + ") called");
        this.brand = brand;
    }

    /**
     * Returns the model of the vehicle.
     *
     * @return the model designation
     */
    public String getModel() {
        LOGGER.info("Method getModel() called");
        return model;
    }

    /**
     * Sets the model of the vehicle.
     *
     * @param model the new model designation
     */
    public void setModel(String model) {
        LOGGER.info("Method setModel(" + model + ") called");
        this.model = model;
    }

    /**
     * Returns the baseline purchase price of the vehicle.
     *
     * @return the base price
     */
    public double getBasePrice() {
        LOGGER.info("Method getBasePrice() called");
        return basePrice;
    }

    /**
     * Sets the baseline purchase price of the vehicle.
     *
     * @param basePrice the new base price
     */
    public void setBasePrice(double basePrice) {
        LOGGER.info("Method setBasePrice(" + basePrice + ") called");
        this.basePrice = basePrice;
    }

    /**
     * Returns the age of the vehicle in years.
     *
     * @return vehicle age in years
     */
    public int getAge() {
        LOGGER.info("Method getAge() called");
        return age;
    }

    /**
     * Sets the age of the vehicle in years.
     *
     * @param age the new age in years
     */
    public void setAge(int age) {
        LOGGER.info("Method setAge(" + age + ") called");
        this.age = age;
    }

    /**
     * Returns the odometer reading in kilometers.
     *
     * @return total kilometers driven
     */
    public double getKm() {
        LOGGER.info("Method getKm() called");
        return km;
    }

    /**
     * Sets the odometer reading in kilometers.
     *
     * @param km the new odometer reading
     */
    public void setKm(double km) {
        LOGGER.info("Method setKm(" + km + ") called");
        this.km = km;
    }

    /**
     * Returns the fuel type of the vehicle.
     *
     * @return the {@link FuelType}
     */
    public FuelType getFuelType() {
        LOGGER.info("Method getFuelType() called");
        return fuelType;
    }

    /**
     * Sets the fuel type of the vehicle.
     *
     * @param fuelType the new {@link FuelType}
     */
    public void setFuelType(FuelType fuelType) {
        LOGGER.info("Method setFuelType(" + fuelType + ") called");
        this.fuelType = fuelType;
    }
}