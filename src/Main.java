// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        final byte MAX_CARS = 20;
        final byte MAX_CUSTOMERS = 20;
        ArrayList<Car> regularCars = new ArrayList<>();
        ArrayList<LuxuryCar> luxuryCars = new ArrayList<>();
        ArrayList<Customer> customers = new ArrayList<>();
        int carId, customerId, cPhoneNumber;
        String cName;
        String carBrand;
        int carModel;
        int carYear;
        int carPricePerDay;
        int insuranceFee;
        byte rentalDays;
        Scanner scanner = new Scanner(System.in);
        byte choice;
        double officeTotalIncome = 0;
        do {

            System.out.println("========================================\n" +
                    "SPEEDWAY RENTALS SYSTEM\n" +
                    "========================================\n" +
                    "1. Add Regular Car\n" +
                    "2. Add Luxury Car\n" +
                    "3. Add Customer\n" +
                    "4. Display All Cars\n" +
                    "5. Display Available Cars\n" +
                    "6. Rent a Car\n" +
                    "7. Return a Car\n" +
                    "8. Search Car by ID\n" +
                    "9. Search Car by Brand\n" +
                    "10. Display All Customers\n" +
                    "0. Exit\n" +
                    "========================================");
            choice = scanner.nextByte();
            switch (choice) {
                case 1: {
                    if (regularCars.size() + luxuryCars.size() >= MAX_CARS) {
                        System.out.println("exceeded the limit");
                        break;
                    }
                    System.out.println("Enter car's id");
                    carId = scanner.nextInt();
                    if (!Car.uniqueId(carId, regularCars, luxuryCars)) {
                        System.out.println("Error: you entered repeated id, please enter a unique one");
                        break;
                    }
                    System.out.println("Enter car's brand");
                    carBrand = scanner.next();
                    System.out.println("Enter car's model");
                    carModel = scanner.nextInt();
                    System.out.println("Enter car's year");
                    carYear = scanner.nextInt();
                    System.out.println("Enter car's price per day");
                    carPricePerDay = scanner.nextInt();
                    Car car = new Car(carId, carBrand, carModel, carYear, carPricePerDay);
                    regularCars.add(car);

                    System.out.println("you entered a new regular car with id:" + carId);
                    break;
                }
                case 2: {
                    if (regularCars.size() + luxuryCars.size() >= MAX_CARS) {
                        System.out.println("exceeded the limit");
                        break;
                    }
                    System.out.println("Enter luxury car's id");
                    carId = scanner.nextInt();
                    if (!Car.uniqueId(carId, regularCars, luxuryCars)) {
                        System.out.println("Error: you entered repeated id, please enter a unique one");
                        break;
                    }
                    System.out.println("Enter luxury car's brand");
                    carBrand = scanner.next();
                    System.out.println("Enter luxury car's model");
                    carModel = scanner.nextInt();
                    System.out.println("Enter luxury car's year");
                    carYear = scanner.nextInt();
                    System.out.println("Enter car's price per day");
                    carPricePerDay = scanner.nextInt();
                    System.out.println("Enter car's insurance fee");
                    insuranceFee = scanner.nextInt();
                    LuxuryCar Lcar = new LuxuryCar(carId, carBrand, carModel, carYear, carPricePerDay, insuranceFee);
                    luxuryCars.add(Lcar);
                    System.out.println("you entered a new luxurious car with id:" + carId);
                    break;
                }
                case 3: {
                    if (customers.size() >= MAX_CUSTOMERS) {
                        System.out.println("exceeded the limit");
                        break;
                    }
                    System.out.println("Enter customers id");
                    customerId = scanner.nextInt();
                    if (!Customer.uniqueId(customerId, customers)) {
                        System.out.println("Error: you entered repeated id, please enter a unique one");
                        break;
                    }
                    System.out.println("Enter customer's name");
                    cName = scanner.next();
                    System.out.println("Enter customer's mobile");
                    cPhoneNumber = scanner.nextInt();
                    Customer customer = new Customer(customerId, cName, cPhoneNumber);
                    customers.add(customer);
                    System.out.println("you entered a new customer with id:" + customerId + "and his name is:" + cName);
                    break;
                }
                case 4: {
                    if (regularCars.isEmpty() && luxuryCars.isEmpty()) {
                        System.out.println("No cars to show");
                        break;
                    }
                    byte counter = 1;
                    for (Car car :
                            regularCars) {
                        System.out.println(counter + "." + car.getBrand());
                        counter++;

                    }
                    counter = 1;
                    for (LuxuryCar car :
                            luxuryCars) {
                        System.out.println(counter + "." + car.getBrand());
                        counter++;
                    }
                    break;
                }
                case 5: {
                    byte counter = 1;
                    for (Car car :
                            regularCars) {
                        if (car.isAvailable()) {
                            System.out.println(counter + "." + car.getBrand());
                            counter++;
                        }

                    }
                    for (LuxuryCar car :
                            luxuryCars) {
                        if (car.isAvailable()) {
                            System.out.println(counter + "." + car.getBrand());
                            counter++;
                        }
                    }
                    System.out.println("number of availavle cars: " + counter);
                    break;
                }
                case 6: {
                    System.out.println("enter customer ID");
                    customerId = scanner.nextInt();
                    Customer customer = null;
                    for (Customer customerVar :
                            customers) {
                        if (customerVar.getId() == customerId) {
                            customer = customerVar;
                            break;
                        }
                    }
                    if (customer == null) {
                        System.out.println("customer not found with this id");
                        break;
                    }
                    if (customer.getRentedCarId() != -1) {
                        System.out.println("you already have a rented car");
                        break;
                    }
                    System.out.println("enter car ID");
                    carId = scanner.nextInt();
                    Car car = null;
                    for (Car carVar :
                            regularCars) {
                        if (carVar.getId() == carId) {
                            car = carVar;
                            break;
                        }
                    }
                    if (car == null) {
                        for (LuxuryCar carVar :
                                luxuryCars) {
                            if (carVar.getId() == carId) {
                                car = carVar;
                                break;
                            }
                        }
                    }
                    if (car == null) {
                        System.out.println("car not found with this id");
                        break;
                    }
                    if (!car.isAvailable()) {
                        System.out.println("car is not available");
                        break;
                    }
                    System.out.println("Enter rental days:");
                    rentalDays = scanner.nextByte();
                    if (rentalDays <= 0) {
                        System.out.println("Rental days must be greater than zero.");
                        break;
                    }
                    if (car instanceof LuxuryCar) {
                        if (rentalDays < ((LuxuryCar) car).getMinRentalDays()) {
                            System.out.println("minimum rental days are:" + ((LuxuryCar) car).getMinRentalDays());
                            break;
                        }
                    }
                    double rentCost = car.getPricePerDay() * rentalDays;

                    double tax = rentCost * car.getTaxRate();

                    double totalCost = rentCost + tax;
                    if (car instanceof LuxuryCar) {
                        totalCost += ((LuxuryCar) car).getInsuranceFee();
                    }

                    car.setAvailable(false);
                    customer.setRentedCarId(carId);
                    customer.setRentedDays(rentalDays);
                    customer.AddTotalPaid(totalCost);
                    officeTotalIncome += totalCost;
                    System.out.println("Customer:" + customer.getName() + " reserved car:" + car.getBrand() + "of model:" + car.getModel() + "for " + rentalDays + " and the final cost is " + totalCost);
                    break;
                }
                case 7: {
                    System.out.println("enter customer's id:");
                    customerId = scanner.nextInt();
                    Customer customer = null;
                    for (Customer customerVar :
                            customers) {
                        if (customerVar.getId() == customerId) {
                            customer = customerVar;
                            break;
                        }
                    }
                    if (customer == null) {
                        System.out.println("customer not found with this id");
                        break;
                    }
                    if (customer.getRentedCarId() == -1) {
                        System.out.println("this customer doesnt have a rented car");
                        break;
                    }
                    Car car = null;
                    for (Car carVar : regularCars) {
                        if (carVar.getId() == customer.getRentedCarId()) {
                            car = carVar;
                            break;
                        }
                    }
                    if (car == null) {
                        for (LuxuryCar carVar : luxuryCars) {
                            if (carVar.getId() == customer.getRentedCarId()) {
                                car = carVar;
                                break;
                            }
                        }
                    }
                    car.setAvailable(true);
                    customer.setRentedCarId(-1);
                    System.out.println("cra is returned successfully!");

                    break;
                }
                case 8: {
                    System.out.println("enter carId");
                    carId = scanner.nextInt();
                    Car car = null;
                    for (Car carVar :
                            regularCars) {
                        if (carVar.getId() == carId) {
                            car = carVar;
                            break;
                        }
                    }
                    if (car == null) {
                        for (LuxuryCar carVar :
                                luxuryCars) {
                            if (carVar.getId() == carId) {
                                car = carVar;
                                break;
                            }
                        }
                    }
                    System.out.println("car's brand:"+car.getBrand()+"model:"+car.getModel()+"of year: "+car.getYear());
                }
                case 9: {

                    System.out.println("Enter car brand:");
                    String searchedBrand = scanner.next();
                    int match = 0;
                    for (Car car : regularCars) {
                        if (car.getBrand().equalsIgnoreCase(searchedBrand)) {
                            System.out.println(
                                    "ID: " + car.getId()
                                            + "Brand: " + car.getBrand()
                                            + "Model: " + car.getModel()
                                            + "Year: " + car.getYear()
                                            + "Price per day: " + car.getPricePerDay()
                                            + "Type: Regular"
                            );
                            match++;
                        }
                    }
                    for (LuxuryCar car : luxuryCars) {

                        if (car.getBrand().equalsIgnoreCase(searchedBrand)) {

                            System.out.println(
                                    "ID: " + car.getId()
                                            + " | Brand: " + car.getBrand()
                                            + " | Model: " + car.getModel()
                                            + " | Year: " + car.getYear()
                                            + " | Price per day: " + car.getPricePerDay()
                                            + " | Type: Luxury"
                            );
                            match++;
                        }
                    }
                    if (match == 0) {
                        System.out.println("No car with the brand \"" + searchedBrand + "\" exists.");
                    }
                    else {
                        System.out.println("Number of matching cars: " + match);
                    }
                    break;
                }
                case 10: {
                    if (customers.isEmpty()) {
                        System.out.println("No customers to display.");
                        break;
                    }
                    int counter = 1;
                    for (Customer customer : customers) {

                        System.out.println("\n" + counter + ".");

                        System.out.println("Customer ID: "+ customer.getId());
                        System.out.println("Name: " + customer.getName());

                        System.out.println("Phone: " + customer.getPhoneNumber());
                        if (customer.getRentedCarId() == -1) {

                            System.out.println("Current car: None");
                        } else {
                            Car rentedCar = null;
                            for (Car car : regularCars) {
                                if (car.getId() == customer.getRentedCarId()) {
                                    rentedCar = car;
                                    break;
                                }
                            }
                            if (rentedCar == null) {
                                for (LuxuryCar car : luxuryCars) {
                                    if (car.getId() == customer.getRentedCarId()) {
                                        rentedCar = car;
                                        break;
                                    }
                                }
                            }
                            if (rentedCar != null) {
                                System.out.println(
                                        "Current car: "
                                                + rentedCar.getBrand()
                                                + " "
                                                + rentedCar.getModel()
                                                + " (ID: "
                                                + rentedCar.getId()
                                                + ")"
                                );

                                System.out.println(
                                        "Rental days: "
                                                + customer.getRentedDays()
                                );

                            }
                            else {
                                System.out.println("Current car: None");
                            }
                        }

                        counter++;
                    }
                    break;
                }
                case 0: {
                    System.out.println("\nThank you for using Speedway Rentals!");

                    System.out.println("Total number of cars: " + Car.getCarCount());

                    System.out.println("Total number of customers: " + Customer.getCount());
                    System.out.println("Total office income: " + officeTotalIncome);
                    break;
                }
            }
        }while (choice != 0) ;

    }
}