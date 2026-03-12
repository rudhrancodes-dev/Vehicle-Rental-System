public class Customer {
    public String id;
    public String name;
    public String phone;

    public Customer(String id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    public String toString() {
        return id + "," + name + "," + phone;
    }
}