public class Rental {
    public String rentalId;
    public String vehicleId;
    public String customerId;
    public int days;
    public double totalCost;

    public Rental(String rentalId, String vehicleId, String customerId, int days, double 	 	    totalCost) {
        this.rentalId = rentalId;
        this.vehicleId = vehicleId;
        this.customerId = customerId;
        this.days = days;
        this.totalCost = totalCost;
    }

    public String toString() {
        return rentalId + "," + vehicleId + "," + customerId + "," + days + "," + totalCost;
    }
}
