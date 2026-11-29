import java.io.*;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Manages the dealership vehicle inventory sorted by final price, handles file I/O
 * for loading and exporting data, and executes fleet analytics.
 */
public class Dealership {
    private static final Logger LOGGER = AppLogger.getLogger();
    private TreeSet<Vehicle> inventory;

    /**
     * Constructs an empty {@code Dealership} with a {@link TreeSet} inventory ordered by final price.
     */
    public Dealership() {
        this.inventory = new TreeSet<>();
        LOGGER.info("Initialized Dealership inventory TreeSet");
    }

    /**
     * Reads vehicle records from a hash-delimited text file and populates the inventory.
     * Falls back to predefined vehicle data if the file is missing or malformed.
     *
     * @param filename the path to the input text file (e.g., {@code vehicles.txt})
     */
    public void loadVehicles(String filename) {
        LOGGER.info("Method loadVehicles(" + filename + ") called");
        File file = new File(filename);
        if (!file.exists()) {
            LOGGER.warning("File '" + filename + "' not found. Falling back to default vehicle list.");
            System.out.println("File '" + filename + "' not found. Loading fallback inventory...");
            loadFallbackVehicles();
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                Vehicle v = parseVehicleLine(line);
                if (v != null) {
                    inventory.add(v);
                }
            }
            LOGGER.info("Successfully loaded " + inventory.size() + " vehicles from " + filename);
        } catch (IOException | IllegalArgumentException e) {
            LOGGER.log(Level.SEVERE, "Exception occurred while reading file '" + filename + "': " + e.getMessage(), e);
            System.out.println("Error reading file: " + e.getMessage() + ". Loading fallback inventory...");
            inventory.clear();
            loadFallbackVehicles();
        }
    }

    /**
     * Parses a single hash-delimited line into either a {@link Vehicle} or {@link ElectricVehicle}.
     *
     * @param line a raw data row formatted as {@code TYPE#brand model#basePrice#age#km#fuelType...}
     * @return the constructed {@link Vehicle} instance, or {@code null} if the type prefix is unrecognized
     */
    private Vehicle parseVehicleLine(String line) {
        LOGGER.info("Method parseVehicleLine() called for input: " + line);
        String[] parts = line.split("#");
        String type = parts[0].trim().toUpperCase();

        String[] nameParts = parts[1].trim().split("\\s+", 2);
        String brand = nameParts[0];
        String model = nameParts.length > 1 ? nameParts[1] : "";

        double basePrice = Double.parseDouble(parts[2].trim());
        int age = Integer.parseInt(parts[3].trim());
        double km = Double.parseDouble(parts[4].trim());
        FuelType fuelType = FuelType.valueOf(parts[5].trim().toUpperCase());

        if ("VEHICLE".equals(type)) {
            return new Vehicle(brand, model, basePrice, age, km, fuelType);
        } else if ("ELECTRIC".equals(type)) {
            int batteryCapacity = Integer.parseInt(parts[6].trim());
            boolean hasHeatPump = parts[7].trim().equalsIgnoreCase("yes");
            return new ElectricVehicle(brand, model, basePrice, age, km, batteryCapacity, hasHeatPump);
        }
        return null;
    }

    /**
     * Populates the inventory with hardcoded fallback vehicle entries when file loading fails.
     */
    private void loadFallbackVehicles() {
        LOGGER.info("Method loadFallbackVehicles() called");
        String[] fallbackData = {
                "VEHICLE#Toyota Corolla#5500000#4#75000#HYBRID",
                "VEHICLE#Volkswagen Golf#4200000#6#120000#DIESEL",
                "VEHICLE#Ford Focus#3100000#8#145000#PETROL",
                "VEHICLE#BMW 320d#7800000#3#60000#DIESEL",
                "VEHICLE#Opel Astra#2200000#11#190000#PETROL",
                "ELECTRIC#Nissan Leaf#4800000#5#65000#HYBRID#40#no",
                "ELECTRIC#Tesla Model 3#11500000#2#38000#HYBRID#75#yes",
                "ELECTRIC#Renault Zoe#3900000#6#82000#HYBRID#52#yes",
                "ELECTRIC#Kia EV6#13200000#1#15000#HYBRID#77#yes",
                "ELECTRIC#VW ID.3#7100000#4#54000#HYBRID#58#no"
        };
        for (String row : fallbackData) {
            inventory.add(parseVehicleLine(row));
        }
    }

    /**
     * Returns the sorted set of vehicles currently held in the dealership inventory.
     *
     * @return a {@link TreeSet} of {@link Vehicle} objects
     */
    public TreeSet<Vehicle> getInventory() {
        LOGGER.info("Method getInventory() called");
        return inventory;
    }

    /**
     * Entry point of the Car Dealership Management System.
     * Loads vehicle data, executes all 7 analytical queries, prints results to the console,
     * and writes identical output to {@code outputDealership.txt}.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        LOGGER.info("Application started: Dealership.main() called");
        Dealership dealership = new Dealership();
        dealership.loadVehicles("vehicles.txt");
        TreeSet<Vehicle> vehicles = dealership.getInventory();

        if (vehicles.isEmpty()) {
            LOGGER.warning("Inventory is empty; terminating analytics execution.");
            System.out.println("No vehicles available in inventory.");
            return;
        }

        try (PrintWriter fileOut = new PrintWriter(new FileWriter("outputDealership.txt"))) {
            java.util.function.Consumer<String> dualPrint = msg -> {
                System.out.println(msg);
                fileOut.println(msg);
            };

            // 1. Fleet Average Mileage
            double totalKm = 0;
            for (Vehicle v : vehicles) {
                totalKm += v.getKm();
            }
            double avgMileage = totalKm / vehicles.size();
            dualPrint.accept(String.format("1. Fleet Average Mileage: %.2f km", avgMileage));

            // 2. Cheapest Vehicle
            Vehicle cheapest = vehicles.first();
            dualPrint.accept("2. Cheapest Vehicle: " + cheapest.toString());

            // 3. Top Electric Vehicle
            ElectricVehicle topEv = null;
            for (Vehicle v : vehicles) {
                if (v instanceof ElectricVehicle) {
                    ElectricVehicle ev = (ElectricVehicle) v;
                    if (topEv == null || ev.getFinalPrice() > topEv.getFinalPrice()) {
                        topEv = ev;
                    }
                }
            }
            if (topEv != null) {
                dualPrint.accept(String.format("3. Top Electric Vehicle (%s %s): Battery Capacity = %d kWh, Average Annual Mileage = %.2f km/yr",
                        topEv.getBrand(), topEv.getModel(), topEv.getBatteryCapacity(), topEv.averageKmPerYear()));
            } else {
                dualPrint.accept("3. Top Electric Vehicle: None found.");
            }

            // 4. Total Fleet Inventory Value
            long totalValue = 0;
            for (Vehicle v : vehicles) {
                totalValue += v.getFinalPrice();
            }
            dualPrint.accept(String.format("4. Total Fleet Inventory Value: %,d", totalValue));

            // 5. Filtered Hybrid Inventory
            double avgPrice = (double) totalValue / vehicles.size();
            dualPrint.accept(String.format("5. Filtered Hybrid Inventory (Price <= Average Price of %,.2f):", avgPrice));
            for (Vehicle v : vehicles) {
                if (v.getFuelType() == FuelType.HYBRID && v.getFinalPrice() <= avgPrice) {
                    dualPrint.accept("   - " + v.toString());
                }
            }

            // 6. Young Inventory Count
            int youngCount = 0;
            for (Vehicle v : vehicles) {
                if (v.getAge() < 5) {
                    youngCount++;
                }
            }
            dualPrint.accept("6. Young Inventory Count (age < 5): " + youngCount);

            // 7. Discount Simulation
            Vehicle target = vehicles.last();
            vehicles.remove(target);
            int oldPrice = target.getFinalPrice();
            target.applyDiscount(10);
            vehicles.add(target);
            dualPrint.accept(String.format("7. Discount Simulation (10%% off %s %s): Old Price = %,d -> New Final Price = %,d",
                    target.getBrand(), target.getModel(), oldPrice, target.getFinalPrice()));

            LOGGER.info("All analytics completed and written to outputDealership.txt");
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Failed to write outputDealership.txt: " + e.getMessage(), e);
            System.err.println("Failed to write outputDealership.txt: " + e.getMessage());
        }
    }
}