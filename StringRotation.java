
import java.util.Scanner;

public class StringRotation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String a = sc.nextLine();

        System.out.print("Enter second string: ");
        String b = sc.nextLine();

        if (a.length() == b.length() &&
            (a + a).contains(b)) {
            System.out.println("Strings are rotations");
        } else {
            System.out.println("Not rotations");
        }

        sc.close();
    }
}t