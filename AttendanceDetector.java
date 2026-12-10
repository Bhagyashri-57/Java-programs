
import java.util.Scanner;

public class AttendanceDetector {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total classes: ");
        int total = sc.nextInt();

        System.out.print("Enter attended classes: ");
        int attended = sc.nextInt();

        if (total <= 0 || attended < 0 || attended > total) {
            System.out.println("Invalid attendance details!");
        } else {
            double percentage = attended * 100.0 / total;

            System.out.println("Attendance: " + percentage + "%");

            if (percentage >= 75)
                System.out.println("Eligible for examination.");
            else
                System.out.println("Attendance shortage!");
        }

        sc.close();
    }
}
