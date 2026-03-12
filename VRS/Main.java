import java.util.*;  // For List, Scanner, etc.
import java.util.UUID;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=   == Vehicle Rental System ===");
        System.out.println("1. Admin Login");
        System.out.println("2. Customer Login");

        int choice = scanner.nextInt();
        scanner.nextLine(); 
        if (choice == 1) {
            adminPanel(scanner);
     
   } else if (choice == 2) {
            customerPanel(scanner);
        } else {
            System.out.println("Invalid choice");
        }
    }

    public static void adminPanel(Scanner scanner) {
        System.out.println("=== Admin Panel ===");
        System.out.println("1. Add Vehicle");
        System.out.println("2. View Vehicles");
        System.out.println("3. Update Vehicle Status");

        int choice = scanner.nextInt();
        scanner.nextLine();  // consume newline

        if (choice == 1) {
            System.out.print("Enter Vehicle ID: ");
            String id = scanner.nextLine();
            System.out.print("Enter Vehicle Type: ");
            String type = scanner.nextLine();
            System.out.print("Enter Brand: ");
            String brand = scanner.nextLine();
            System.out.print("Enter Model: ");
            String model = scanner.nextLine();
            System.out.print("Enter Rent per Day: ");
            double rentPerDay = scanner.nextDouble();
            scanner.nextLine();  // consume newline

            Vehicle vehicle = new Vehicle(id, type, brand, model, rentPerDay, true);
            VehicleManager.addVehicle(vehicle);
            System.out.println("Vehicle added successfully.");
        } else if (choice == 2) {
            List<Vehicle> vehicles = VehicleManager.getAllVehicles();
            for (Vehicle vehicle : vehicles) {
                System.out.println(vehicle.id + " - " + vehicle.brand + " " + vehicle.model);
            }
        } else if (choice == 3) {
            System.out.print("Enter Vehicle ID to update status: ");
            String id = scanner.nextLine();
            System.out.print("Enter Availability (true/false): ");
            boolean isAvailable = scanner.nextBoolean();
            VehicleManager.updateVehicleStatus(id, isAvailable);
            System.out.println("Vehicle status updated.");
        }
    }

    public static void customerPanel(Scanner scanner) {
        System.out.println("=== Customer Panel ===");
        System.out.println("1. Rent Vehicle");
        System.out.println("2. Return Vehicle");

        int choice = scanner.nextInt();
        scanner.nextLine();  // consume newline

        if (choice == 1) {
            System.out.print("Enter Vehicle ID to rent: ");
            String vehicleId = scanner.nextLine();
            System.out.print("Enter Customer ID: ");
            String customerId = scanner.nextLine();
            System.out.print("Enter Rental Duration (days): ");
            int days = scanner.nextInt();

            List<Vehicle> vehicles = VehicleManager.getAllVehicles();
            for (Vehicle vehicle : vehicles) {
                if (vehicle.id.equals(vehicleId) && vehicle.isAvailable) {
                    double totalCost = vehicle.rentPerDay * days;
                    Rental rental = new Rental(UUID.randomUUID().toString(), vehicleId, customerId, days, 		totalCost);
                    RentalManager.createRental(rental);
                    VehicleManager.updateVehicleStatus(vehicleId, false);  // Mark vehicle as rented
                    System.out.println("Vehicle rented successfully. Total cost: " + totalCost);
                    return;
                }
            }
            System.out.println("Vehicle is not available.");
        } else if (choice == 2) {
            System.out.print("Enter Rental ID to return: ");
            String rentalId = scanner.nextLine();
            // Additional logic for returning vehicle (update status, etc.)
        }
    }
}
