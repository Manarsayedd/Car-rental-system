import java.util.ArrayList;

public class Customer {
    private int id;
    private String name;
    private int phoneNumber;
    private int rentedCarId=-1;
    private byte rentedDays=0;
    private double totalPaid=0;
    static private int count;

    public Customer(int id, String name, int phoneNumber) {
        this.id = id;
        this.name = name;
        this.phoneNumber = phoneNumber;
        count++;
    }
    public static boolean uniqueId(int id, ArrayList<Customer> customers){
        for (Customer customer:
                customers) {
            if(customer.getId() == id){
                return false;
            }
        }
        return true;
    }
    public void setRentedCarId(int rentedCarId) {
        this.rentedCarId = rentedCarId;
    }

    public void setRentedDays(byte rentedDays) {
        this.rentedDays = rentedDays;
    }

    public void AddTotalPaid(double totalPaid) {
        this.totalPaid += totalPaid;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }

    public int getRentedCarId() {
        return rentedCarId;
    }

    public byte getRentedDays() {
        return rentedDays;
    }

    public double getTotalPaid() {
        return totalPaid;
    }

    public static int getCount() {
        return count;
    }
}
