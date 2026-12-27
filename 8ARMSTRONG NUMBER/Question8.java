import java.util.Scanner;

public class Question8 {
    static boolean isArmstrong(int number) {
        int digits = String.valueOf(number).length();
        long sum = 0;
        int temp = number;

        while (temp > 0) {
            int digit = temp % 10;
            sum += (long) Math.pow(digit, digits);
            temp = temp / 10;
        }
        return sum == number;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();

        if (isArmstrong(number)) {
            System.out.println(number + " is an Armstrong Number");
        } else {
            System.out.println(number + " is Not an Armstrong Number");
        }
        sc.close();
    }
}
