import java.util.Scanner;

public class Question14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String type = sc.nextLine().trim();
        String number = sc.nextLine();
        String name = sc.nextLine();
        double price = Double.parseDouble(sc.nextLine().trim());
        int days = Integer.parseInt(sc.nextLine().trim());

        Vehicle v;
        if (type.equalsIgnoreCase("Car")) {
            v = new Car(number, name, price);
        } else {
            v = new Bike(number, name, price);
        }

        System.out.println("Vehicle Type: " + type);
        System.out.println("Vehicle Name: " + v.name);
        System.out.println("Total Rent: " + v.calculateRent(days));
        sc.close();
    }
}

class Vehicle {
    String number;
    String name;
    double pricePerDay;

    Vehicle(String number, String name, double pricePerDay) {
        this.number = number;
        this.name = name;
        this.pricePerDay = pricePerDay;
    }

    double calculateRent(int days) {
        return pricePerDay * days;
    }
}

class Car extends Vehicle {
    Car(String number, String name, double pricePerDay) {
        super(number, name, pricePerDay);
    }

    @Override
    double calculateRent(int days) {
        return pricePerDay * days * 110 / 100;
    }
}

class Bike extends Vehicle {
    Bike(String number, String name, double pricePerDay) {
        super(number, name, pricePerDay);
    }

    @Override
    double calculateRent(int days) {
        return pricePerDay * days * 105 / 100;
    }
}