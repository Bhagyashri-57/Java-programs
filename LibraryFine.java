
import java.util.Scanner;

public class LibraryFine {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of late days: ");
        int days = sc.nextInt();

        int fine;

        if (days <= 0)
            fine = 0;
        else if (days <= 5)
            fine = days * 2;
        else if (days <= 10)
            fine = 10 + (days - 5) * 5;
        else
            fine = 35 + (days - 10) * 10;

        System.out.println("\nLibrary Fine: Rs." + fine);

        sc.close();
    }
}
