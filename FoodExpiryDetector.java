
import java.util.Scanner;
import java.time.LocalDate;

public class FoodExpiryDetector {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter product name: ");
        String name = sc.nextLine();

        System.out.print("Enter expiry date (YYYY-MM-DD): ");
        LocalDate expiry = LocalDate.parse(sc.nextLine());

        LocalDate today = LocalDate.now();

        System.out.println("\n--- Food Safety Report ---");

        if (expiry.isBefore(today)) {
            System.out.println(name + " is EXPIRED!");
        } else if (expiry.equals(today)) {
            System.out.println(name + " expires TODAY!");
        } else {
            System.out.println(name + " is SAFE.");
            System.out.println("Days remaining: "
                    + java.time.temporal.ChronoUnit.DAYS
                    .between(today, expiry));
        }

        sc.close();
    }
}
