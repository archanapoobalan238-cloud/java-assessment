import java.util.Scanner;

class Employee {
    int id;
    String name;
    int basicSalary;
    int bonus;

    void acceptDetails(Scanner sc) {
        id = Integer.parseInt(sc.nextLine().trim());
        name = sc.nextLine();
        basicSalary = Integer.parseInt(sc.nextLine().trim());
        bonus = Integer.parseInt(sc.nextLine().trim());
    }

    int calculateTotalSalary() {
        return basicSalary + bonus;
    }

    void displayDetails() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + calculateTotalSalary());
    }
}

public class Question11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Employee emp = new Employee();
        emp.acceptDetails(sc);
        emp.displayDetails();
        sc.close();
    }
}