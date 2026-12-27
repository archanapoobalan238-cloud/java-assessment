import java.util.Scanner;

public class Question2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int amount = sc.nextInt();
        boolean premium = sc.nextBoolean();

        int discount;
        if (amount >= 10000) {
            discount = 30;
        } else if (amount >= 5000) {
            discount = 20;
        } else if (amount >= 1000) {
            discount = 10;
        } else {
            discount = 0;
        }
        int extra = premium ? 5 : 0;

        double total = amount * (100 - discount) / 100.0;
        total = total * (100 - extra) / 100.0;

        System.out.println("Purchase Amount: " + amount);
        System.out.println("Discount: " + discount + "%");
        System.out.println("Premium Discount: " + extra + "%");
        if (total == (int) total) {
            System.out.println("Final Amount: " + (int) total);
        } else {
            System.out.printf("Final Amount: %.2f%n", total);
        }
        sc.close();
    }
}