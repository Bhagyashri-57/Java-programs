import java.util.Scanner;

public class ElectricityMonitor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter electricity units consumed: ");
        int units = sc.nextInt();

        double bill;

        if (units <= 100) {
            bill = units * 2;
        } else if (units <= 200) {
            bill = 100 * 2 + (units - 100) * 4;
        } else {
            bill = 100 * 2 + 100 * 4 + (units - 200) * 6;
        }

        System.out.println("Electricity Bill: ₹ " + bill);

        if (units > 200) {
            System.out.println("Warning: High electricity consumption!");
            System.out.println("Try reducing electricity usage.");
        } else {
            System.out.println("Electricity usage is normal.");
        }

        sc.close();
    }
}