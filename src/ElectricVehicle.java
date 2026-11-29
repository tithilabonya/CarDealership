public class ElectricVehicle extends Vehicle implements ElectricInterface {
    private int batteryCapacity;
    private boolean hasHeatPump;

    public ElectricVehicle(String brand, String model, double basePrice, int age, double km,
                           int batteryCapacity, boolean hasHeatPump) {
        super(brand, model, basePrice, age, km, FuelType.HYBRID);
        this.batteryCapacity = batteryCapacity;
        this.hasHeatPump = hasHeatPump;
    }

    @Override
    public int getFinalPrice() {
        double price = super.getFinalPrice();

        if (batteryCapacity >= 60) {
            price *= 1.10;
        }
        if (hasHeatPump) {
            price *= 1.05;
        }
        return (int) Math.round(price);
    }

    @Override
    public boolean hasSameRangeCategory(Vehicle other) {
        if (other instanceof ElectricVehicle) {
            ElectricVehicle otherEv = (ElectricVehicle) other;
            return Math.abs(this.batteryCapacity - otherEv.batteryCapacity) <= 5;
        }
        return false;
    }

    @Override
    public int batteryCostShare() {
        return batteryCapacity * 25000;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Battery: %d kWh | Heat Pump: %s",
                batteryCapacity, hasHeatPump ? "Yes" : "No");
    }

    // Getters and Setters
    public int getBatteryCapacity() { return batteryCapacity; }
    public void setBatteryCapacity(int batteryCapacity) { this.batteryCapacity = batteryCapacity; }

    public boolean isHasHeatPump() { return hasHeatPump; }
    public void setHasHeatPump(boolean hasHeatPump) { this.hasHeatPump = hasHeatPump; }
}
