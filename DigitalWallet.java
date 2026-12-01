import java.util.Scanner;

public class DigitalWallet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double balance = 5000;

        System.out.println("1. Check Balance");
        System.out.println("2. Add Money");
        System.out.println("3. Send Money");

        System.out.print("Choose option: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Balance: Rs." + balance);
                break;

            case 2:
                System.out.print("Enter amount: ");
                double add = sc.nextDouble();

                if (add > 0) {
                    balance += add;
                    System.out.println("Updated Balance: " + balance);
                } else {
                    System.out.println("Invalid amount");
                }
                break;

            case 3:
                System.out.print("Enter amount: ");
                double send = sc.nextDouble();

                if (send > 0 && send <= balance) {
                    balance -= send;
                    System.out.println("Payment Successful");
                    System.out.println("Remaining: " + balance);
                } else {
                    System.out.println("Transaction Failed");
                }
                break;

            default:
                System.out.println("Invalid Option");
        }

        sc.close();
    }
}