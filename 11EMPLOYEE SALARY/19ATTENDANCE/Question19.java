import java.util.ArrayList;
import java.util.Scanner;

public class Question19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        ArrayList<Integer> students = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            students.add(sc.nextInt());
        }
        int add = sc.nextInt();
        int remove = sc.nextInt();
        int search = sc.nextInt();

        students.add(add);
        System.out.println("Student Added: " + add);

        if (students.remove(Integer.valueOf(remove))) {
            System.out.println("Student Removed: " + remove);
        } else {
            System.out.println("Student Not Found: " + remove);
        }

        if (students.contains(search)) {
            System.out.println("Student " + search + " is Present");
        } else {
            System.out.println("Student " + search + " is Absent");
        }

        System.out.println("Final Attendance: " + students);
        sc.close();
    }
}