/**
 * Defines electric-vehicle-specific operations such as range category comparison
 * and battery cost estimation.
 */
public interface ElectricInterface {

    /**
     * Checks whether another vehicle is an {@link ElectricVehicle} with a battery
     * capacity within 5 kWh of this vehicle.
     *
     * @param other the vehicle to compare against
     * @return {@code true} if both are electric vehicles with capacities differing by at most 5 kWh;
     *         {@code false} otherwise
     */
    boolean hasSameRangeCategory(Vehicle other);

    /**
     * Calculates the estimated monetary value share of the battery pack
     * at 25,000 currency units per kWh.
     *
     * @return estimated battery cost share
     */
    int batteryCostShare();
}