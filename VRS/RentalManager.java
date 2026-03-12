import java.io.*;
import java.util.*;

public class RentalManager {
    private static final String RENTAL_FILE = "data/rentals.txt";

    public static void createRental(Rental rental) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(RENTAL_FILE, true))) {
            writer.write(rental.toString());
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error creating rental: " + e.getMessage());
        }
    }

    public static List<Rental> getAllRentals() {
        List<Rental> rentals = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(RENTAL_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                Rental rental = new Rental(data[0], data[1], data[2], Integer.parseInt(data[3]), 			Double.parseDouble(data[4]));
                rentals.add(rental);
            }
        } catch (IOException e) {
            System.out.println("Error reading rentals: " + e.getMessage());
        }
        return rentals;
    }
}