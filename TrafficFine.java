
import java.util.Scanner;

public class TrafficFine {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("     TRAFFIC FINE CALCULATOR");
        System.out.println("================================");

        System.out.print("Enter Vehicle Number: ");
        String vehicle = sc.nextLine();

        System.out.print("Enter Driver Name: ");
        String name = sc.nextLine();

        System.out.println("\nSelect Traffic Violation:");
        System.out.println("1. No Helmet");
        System.out.println("2. Overspeeding");
        System.out.println("3. No Driving License");
        System.out.println("4. Signal Jumping");
        System.out.println("5. No Seat Belt");

        System.out.print("\nEnter your choice: ");
        int choice = sc.nextInt();

        int fine = 0;
        String violation = "";

        switch (choice) {

            case 1:
                violation = "No Helmet";
                fine = 500;
                break;

            case 2:
                violation = "Overspeeding";
                fine = 1000;
                break;

            case 3:
                violation = "No Driving License";
                fine = 5000;
                break;

            case 4:
                violation = "Signal Jumping";
                fine = 1000;
                break;

            case 5:
                violation = "No Seat Belt";
                fine = 500;
                break;

            default:
                System.out.println("Invalid Choice!");
                sc.close();
                return;
        }

        System.out.println("\n========== FINE RECEIPT ==========");
        System.out.println("Driver Name   : " + name);
        System.out.println("Vehicle Number: " + vehicle);
        System.out.println("Violation     : " + violation);
        System.out.println("Fine Amount   : Rs." + fine);
        System.out.println("==================================");
        System.out.println("Please follow traffic rules!");

        sc.close();
    }
}
