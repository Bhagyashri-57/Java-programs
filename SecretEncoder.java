
import java.util.Scanner;

public class SecretEncoder {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your message: ");
        String message = sc.nextLine();

        String encrypted = "";

        for (int i = 0; i < message.length(); i++) {

            char ch = message.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                ch = (char) ((ch - 'a' + 3) % 26 + 'a');
            }
            else if (ch >= 'A' && ch <= 'Z') {
                ch = (char) ((ch - 'A' + 3) % 26 + 'A');
            }

            encrypted += ch;
        }

        System.out.println("Original Message: " + message);
        System.out.println("Secret Message: " + encrypted);

        sc.close();
    }
}
