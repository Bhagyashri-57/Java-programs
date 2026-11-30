
import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    String usn;
    String route;
    int seatNumber;

    Student(String name, String usn, String route, int seatNumber) {
        this.name = name;
        this.usn = usn;
        this.route = route;
        this.seatNumber = seatNumber;
    }

    void display() {
        System.out.println(
            seatNumber + "      " + name + "      " +
            usn + "      " + route
        );
    }
}

public class CollegeBusAllocation {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static final int TOTAL_SEATS = 10;

    static void allocateSeat() {

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter USN: ");
        String usn = sc.nextLine();

        System.out.print("Enter bus route: ");
        String route = sc.nextLine();

        for (Student s : students) {
            if (s.usn.equalsIgnoreCase(usn)) {
                System.out.println("Student already registered!");
                return;
            }
        }

        for (int i = 1; i <= TOTAL_SEATS; i++) {

            boolean occupied = false;

            for (Student s : students) {
                if (s.seatNumber == i) {
                    occupied = true;
                    break;
                }
            }

            if (!occupied) {

                students.add(
                    new Student(name, usn, route, i)
                );

                System.out.println("Seat allocated successfully!");
                System.out.println("Your seat number is: " + i);
                return;
            }
        }

        System.out.println("Sorry! All seats are occupied.");
    }

    static void displaySeats() {

        System.out.println("\n--- BUS SEAT STATUS ---");

        for (int i = 1; i <= TOTAL_SEATS; i++) {

            boolean occupied = false;

            for (Student s : students) {
                if (s.seatNumber == i) {
                    System.out.println(
                        "Seat " + i + " : OCCUPIED by " + s.name
                    );
                    occupied = true;
                    break;
                }
            }

            if (!occupied) {
                System.out.println("Seat " + i + " : AVAILABLE");
            }
        }
    }

    static void displayStudents() {

        System.out.println("\n--- STUDENT ALLOCATION LIST ---");
        System.out.println("Seat   Name   USN   Route");

        for (Student s : students) {
            s.display();
        }

        if (students.isEmpty()) {
            System.out.println("No students registered.");
        }
    }

    static void cancelSeat() {

        System.out.print("Enter USN to cancel seat: ");
        String usn = sc.nextLine();

        for (Student s : students) {

            if (s.usn.equalsIgnoreCase(usn)) {

                System.out.println(
                    "Seat " + s.seatNumber + " cancelled successfully!"
                );

                students.remove(s);
                return;
            }
        }

        System.out.println("Student not found!");
    }

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== COLLEGE BUS ALLOCATION =====");
            System.out.println("1. Allocate Seat");
            System.out.println("2. View Seat Status");
            System.out.println("3. View Student List");
            System.out.println("4. Cancel Seat");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    allocateSeat();
                    break;

                case 2:
                    displaySeats();
                    break;

                case 3:
                    displayStudents();
                    break;

                case 4:
                    cancelSeat();
                    break;

                case 5:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
