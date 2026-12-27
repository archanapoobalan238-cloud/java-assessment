import java.util.Scanner;

public class Question16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String type = sc.nextLine().trim();
        double amount = Double.parseDouble(sc.nextLine().trim());

        Payment p; // parent reference
        if (type.equalsIgnoreCase("UPI")) {
            p = new UPIPayment();
        } else {
            p = new CardPayment();
        }

        p.processPayment(amount);
        sc.close();
    }
}

class Payment {
    void processPayment(double amount) {
        show("Unknown", amount, 0);
    }

    void show(String method, double amount, double charge) {
        System.out.println("Payment Method: " + method);
        System.out.println("Transaction Amount: " + amount);
        System.out.println("Additional Charge: " + charge);
        System.out.println("Final Amount: " + (amount + charge));
    }
}

class UPIPayment extends Payment {
    @Override
    void processPayment(double amount) {
        show("UPI", amount, amount * 1 / 100);
    }
}

class CardPayment extends Payment {
    @Override
    void processPayment(double amount) {
        show("CARD", amount, amount * 2 / 100);
    }
}