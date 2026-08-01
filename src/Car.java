import java.util.ArrayList;

public class Car {
     private final int id;
     private final String brand;
     private final int model;
     private final int year;
     private double pricePerDay;
     private boolean available;
     static private int carCount=0;
     private static final double taxRate = 0.14;
    public Car(int id,String brand,int model,int year,double pricePerDay) {
        this.id = id;
        this. brand = brand;
        this.model = model;
        this.year=  year;
        this.pricePerDay = pricePerDay;
        carCount++;
        available  = true;
    }
    public void setPricePerDay(double pricePerDay) {
        this.pricePerDay = pricePerDay;
    }
    public static boolean uniqueId(int id, ArrayList<Car> regularCars,ArrayList<LuxuryCar> luxuryCars){
        for (Car car:
             regularCars) {
            if(car.getId() == id){
                return false;
            }
        }
        for (Car car:
             luxuryCars) {
            if(car.getId() == id){
                return false;
            }
        }
        return true;
    }

    public int getId() {
        return id;
    }

    public String getBrand() {
        return brand;
    }

    public int getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }

    public boolean isAvailable() {
        return available;
    }

    public static int getCarCount() {
        return carCount;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public double getTaxRate() {
        return taxRate;
    }
}
