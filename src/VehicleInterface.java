/**
 * Defines core pricing, mileage, and formatting operations for dealership vehicles.
 */
public interface VehicleInterface {

    /**
     * Reduces the vehicle's base price by a given integer percentage.
     *
     * @param percentage the discount percentage to apply (1 to 100)
     */
    void applyDiscount(int percentage);

    /**
     * Calculates and returns the final selling price after depreciation and fuel modifiers.
     *
     * @return the calculated final price as an integer
     */
    int getFinalPrice();

    /**
     * Calculates the average distance driven per year.
     *
     * @return average kilometers driven annually
     */
    double averageKmPerYear();

    /**
     * Returns a formatted string representation of the vehicle's current state.
     *
     * @return string detailing vehicle attributes, average mileage, and final price
     */
    @Override
    String toString();
}