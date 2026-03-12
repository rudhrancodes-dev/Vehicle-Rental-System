public class Vehicle {
    public String id;
    public String type;
    public String brand;
    public String model;
    public double rentPerDay;
    public boolean isAvailable;

    public Vehicle(String id, String type, String brand, String model, double rentPerDay, 		    boolean isAvailable) {
        this.id = id;
        this.type = type;
        this.brand = brand;
        this.model = model;
        this.rentPerDay = rentPerDay;
        this.isAvailable = isAvailable;
    }

    public String toString() {
        return id + "," + type + "," + brand + "," + model + "," + rentPerDay + "," + isAvailable;
    }
}