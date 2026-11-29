import java.util.logging.Logger;

/**
 * Represents an electric vehicle in the dealership inventory, extending {@link Vehicle}
 * with battery capacity and heat pump attributes.
 */
public class ElectricVehicle extends Vehicle implements ElectricInterface {
    private static final Logger LOGGER = AppLogger.getLogger();

    private int batteryCapacity;
    private boolean hasHeatPump;

    /**
     * Constructs a new {@code ElectricVehicle} and sets its superclass fuel type to {@link FuelType#HYBRID}.
     *
     * @param brand           the manufacturer brand name
     * @param model           the model designation
     * @param basePrice       the baseline purchase price
     * @param age             the vehicle's age in years
     * @param km              the odometer reading in kilometers
     * @param batteryCapacity the battery capacity in kilowatt-hours (kWh)
     * @param hasHeatPump     {@code true} if equipped with an energy-saving heat pump
     */
    public ElectricVehicle(String brand, String model, double basePrice, int age, double km,
                           int batteryCapacity, boolean hasHeatPump) {
        super(brand, model, basePrice, age, km, FuelType.HYBRID);
        this.batteryCapacity = batteryCapacity;
        this.hasHeatPump = hasHeatPump;
        LOGGER.info("Created ElectricVehicle instance: " + brand + " " + model + " (" + batteryCapacity + " kWh)");
    }

    /**
     * Computes the final selling price by applying electric component surcharges
     * (+10% if battery capacity is at least 60 kWh, +5% if equipped with a heat pump)
     * on top of the base vehicle price calculation.
     *
     * @return the rounded final selling price
     */
    @Override
    public int getFinalPrice() {
        LOGGER.info("Method ElectricVehicle.getFinalPrice() called for " + brand + " " + model);
        double price = super.getFinalPrice();

        if (batteryCapacity >= 60) {
            price *= 1.10;
        }
        if (hasHeatPump) {
            price *= 1.05;
        }
        return (int) Math.round(price);
    }

    /**
     * Determines whether {@code other} is an {@code ElectricVehicle} whose battery capacity
     * differs from this vehicle's capacity by at most 5 kWh.
     *
     * @param other the vehicle to compare against
     * @return {@code true} if both are electric vehicles in the same range category; {@code false} otherwise
     */
    @Override
    public boolean hasSameRangeCategory(Vehicle other) {
        LOGGER.info("Method hasSameRangeCategory() called for " + brand + " " + model);
        if (other instanceof ElectricVehicle) {
            ElectricVehicle otherEv = (ElectricVehicle) other;
            return Math.abs(this.batteryCapacity - otherEv.batteryCapacity) <= 5;
        }
        return false;
    }

    /**
     * Calculates the estimated monetary share of the battery package at 25,000 currency units per kWh.
     *
     * @return estimated monetary value of the battery
     */
    @Override
    public int batteryCostShare() {
        LOGGER.info("Method batteryCostShare() called for " + brand + " " + model);
        return batteryCapacity * 25000;
    }

    /**
     * Returns a formatted string representation including battery capacity and heat pump presence.
     *
     * @return formatted electric vehicle state string
     */
    @Override
    public String toString() {
        LOGGER.info("Method ElectricVehicle.toString() called for " + brand + " " + model);
        return super.toString() + String.format(" | Battery: %d kWh | Heat Pump: %s",
                batteryCapacity, hasHeatPump ? "Yes" : "No");
    }

    /**
     * Returns the battery capacity in kWh.
     *
     * @return battery capacity in kWh
     */
    public int getBatteryCapacity() {
        LOGGER.info("Method getBatteryCapacity() called");
        return batteryCapacity;
    }

    /**
     * Sets the battery capacity in kWh.
     *
     * @param batteryCapacity the new battery capacity in kWh
     */
    public void setBatteryCapacity(int batteryCapacity) {
        LOGGER.info("Method setBatteryCapacity(" + batteryCapacity + ") called");
        this.batteryCapacity = batteryCapacity;
    }

    /**
     * Returns whether the electric vehicle is equipped with a heat pump.
     *
     * @return {@code true} if equipped with a heat pump; {@code false} otherwise
     */
    public boolean isHasHeatPump() {
        LOGGER.info("Method isHasHeatPump() called");
        return hasHeatPump;
    }

    /**
     * Sets whether the electric vehicle is equipped with a heat pump.
     *
     * @param hasHeatPump {@code true} if equipped with a heat pump
     */
    public void setHasHeatPump(boolean hasHeatPump) {
        LOGGER.info("Method setHasHeatPump(" + hasHeatPump + ") called");
        this.hasHeatPump = hasHeatPump;
    }
}