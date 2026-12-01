import java.util.Scanner;

public class DataUsage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total data in GB: ");
        double total = sc.nextDouble();

        System.out.print("Enter used data in GB: ");
        double used = sc.nextDouble();

        if (total <= 0 || used < 0 || used > total) {
            System.out.println("Invalid data");
        } else {
            double remaining = total - used;
            double percentage = (used / total) * 100;

            System.out.println("Remaining Data: " + remaining + " GB");
            System.out.println("Usage: " + percentage + "%");

            if (percentage >= 90)
                System.out.println("Warning: Data almost exhausted!");
            else
                System.out.println("Data usage normal");
        }

        sc.close();
    }
}