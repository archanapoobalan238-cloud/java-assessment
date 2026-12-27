import java.util.ArrayList;
import java.util.Scanner;

public class Question20 {
    static Patient find(ArrayList<Patient> list, int id) {
        for (Patient p : list) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        ArrayList<Patient> patients = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int id = sc.nextInt();
            String name = sc.next();
            int age = sc.nextInt();
            patients.add(new Patient(id, name, age));
        }
        int searchId = sc.nextInt();
        int updateId = sc.nextInt();
        int newAge = sc.nextInt();
        int removeId = sc.nextInt();

        Patient found = find(patients, searchId);
        if (found != null) {
            System.out.println("Patient Found: " + found);
        } else {
            System.out.println("Patient Not Found: " + searchId);
        }

        Patient update = find(patients, updateId);
        if (update != null) {
            update.setAge(newAge);
            System.out.println("Patient Age Updated Successfully");
        } else {
            System.out.println("Patient Not Found: " + updateId);
        }

        Patient remove = find(patients, removeId);
        if (remove != null) {
            patients.remove(remove);
            System.out.println("Patient Removed Successfully");
        } else {
            System.out.println("Patient Not Found: " + removeId);
        }

        System.out.println("Final Patient List:");
        for (Patient p : patients) {
            System.out.println(p);
        }
        sc.close();
    }
}

class Patient {
    private int id;
    private String name;
    private int age;

    Patient(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    int getId() {
        return id;
    }

    void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return id + " " + name + " " + age;
    }
}