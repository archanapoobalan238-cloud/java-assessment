import java.util.Scanner;

public class Question15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String role = sc.nextLine().trim();
        int id = Integer.parseInt(sc.nextLine().trim());
        String name = sc.nextLine();
        double salary = Double.parseDouble(sc.nextLine().trim());

        Employee emp; // parent reference
        if (role.equalsIgnoreCase("Developer")) {
            emp = new Developer(id, name, salary);
        } else {
            emp = new Manager(id, name, salary);
        }

        System.out.println("Employee Name: " + emp.name);
        System.out.println("Role: " + role);
        System.out.println("Total Salary: " + emp.calculateSalary());
        sc.close();
    }
}

class Employee {
    int id;
    String name;
    double basicSalary;

    Employee(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    double calculateSalary() {
        return basicSalary;
    }
}

class Developer extends Employee {
    Developer(int id, String name, double basicSalary) {
        super(id, name, basicSalary);
    }

    @Override
    double calculateSalary() {
        return basicSalary * 120 / 100;
    }
}

class Manager extends Employee {
    Manager(int id, String name, double basicSalary) {
        super(id, name, basicSalary);
    }

    @Override
    double calculateSalary() {
        return basicSalary * 140 / 100;
    }
}