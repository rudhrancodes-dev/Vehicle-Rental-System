import java.io.*;
import java.util.*;

public class VehicleManager {
    private static final String VEHICLE_FILE = "data/vehicles.txt";
    
    public static void addVehicle(Vehicle vehicle) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(VEHICLE_FILE, true))) {
            writer.write(vehicle.toString());
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error adding vehicle: " + e.getMessage());
        }
    }

    public static List<Vehicle> getAllVehicles() {
        List<Vehicle> vehicles = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(VEHICLE_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                Vehicle vehicle = new Vehicle(data[0], data[1], data[2], data[3], 					Double.parseDouble(data[4]), Boolean.parseBoolean(data[5]));
                vehicles.add(vehicle);
            }
        } catch (IOException e) {
            System.out.println("Error reading vehicles: " + e.getMessage());
        }
        return vehicles;
    }

    public static void updateVehicleStatus(String vehicleId, boolean isAvailable) {
        List<Vehicle> vehicles = getAllVehicles();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(VEHICLE_FILE))) {
            for (Vehicle vehicle : vehicles) {
                if (vehicle.id.equals(vehicleId)) {
                    vehicle.isAvailable = isAvailable;
                }
                writer.write(vehicle.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error updating vehicle status: " + e.getMessage());
        }
    }
}
