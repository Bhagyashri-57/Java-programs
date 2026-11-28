
import java.util.Scanner;

public class SmartShoppingCart {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] products = {
            "Laptop",
            "Headphones",
            "Keyboard",
            "Mouse",
            "Smart Watch",
            "USB Cable"
        };

        double[] prices = {
            45000, 1500, 1200, 600, 2500, 250
        };

        int[] quantity = new int[products.length];

        int choice;
        int qty;

        System.out.println("================================");
        System.out.println("     SMART SHOPPING CART");
        System.out.println("================================");

        do {
            System.out.println("\n1. View Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. View Shopping Cart");
            System.out.println("4. Generate Bill");
            System.out.println("5. Exit");

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nAVAILABLE PRODUCTS");

                    for (int i = 0; i < products.length; i++) {
                        System.out.println((i + 1) + ". "
                                + products[i] + " - Rs." + prices[i]);
                    }
                    break;

                case 2:
                    System.out.print("Enter product number: ");
                    int productNo = sc.nextInt();

                    if (productNo >= 1 &&
                        productNo <= products.length) {

                        System.out.print("Enter quantity: ");
                        qty = sc.nextInt();

                        if (qty > 0) {
                            quantity[productNo - 1] += qty;

                            System.out.println(
                                products[productNo - 1]
                                + " added to cart successfully!");
                        } else {
                            System.out.println("Invalid quantity!");
                        }

                    } else {
                        System.out.println("Invalid product number!");
                    }
                    break;

                case 3:
                    System.out.println("\nYOUR SHOPPING CART");

                    double cartTotal = 0;

                    for (int i = 0; i < products.length; i++) {

                        if (quantity[i] > 0) {

                            double itemTotal =
                                prices[i] * quantity[i];

                            System.out.println(
                                products[i] + " x " + quantity[i]
                                + " = Rs." + itemTotal);

                            cartTotal += itemTotal;
                        }
                    }

                    System.out.println("Total: Rs." + cartTotal);
                    break;

                case 4:
                    double total = 0;

                    System.out.println("\n========== FINAL BILL ==========");

                    for (int i = 0; i < products.length; i++) {

                        if (quantity[i] > 0) {

                            double itemTotal =
                                prices[i] * quantity[i];

                            System.out.println(
                                products[i] + " x " + quantity[i]
                                + " = Rs." + itemTotal);

                            total += itemTotal;
                        }
                    }

                    if (total == 0) {
                        System.out.println("Your cart is empty!");
                        break;
                    }

                    double discount = 0;

                    if (total >= 2000) {
                        discount = total * 0.10;
                    }

                    double finalAmount = total - discount;

                    System.out.println("-------------------------------");
                    System.out.println("Subtotal: Rs." + total);
                    System.out.println("Discount: Rs." + discount);
                    System.out.println("Final Amount: Rs." + finalAmount);
                    System.out.println("-------------------------------");
                    System.out.println("Thank you for shopping!");

                    break;

                case 5:
                    System.out.println("Thank you! Visit Again.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}