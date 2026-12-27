import java.util.Scanner;

public class Question13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int roll = Integer.parseInt(sc.nextLine().trim());
        String name = sc.nextLine();
        int marks = Integer.parseInt(sc.nextLine().trim());

        Student s = new Student(roll, name);
        s.setMarks(marks);
        s.display();
        sc.close();
    }
}

class Student {
    private int rollNumber;
    private String name;
    private int marks;

    Student(int rollNumber, String name) {
        this.rollNumber = rollNumber;
        this.name = name;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        } else {
            System.out.println("Invalid Marks");
        }
    }

    String getGrade() {
        if (marks >= 90) return "A";
        if (marks >= 75) return "B";
        if (marks >= 60) return "C";
        return "Fail";
    }

    void display() {
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Student Name: " + name);
        System.out.println("Marks: " + getMarks());
        System.out.println("Grade: " + getGrade());
    }
}
