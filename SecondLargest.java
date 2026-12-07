
public class SecondLargest {
    public static void main(String[] args) {

        int[] arr = {10, 45, 23, 89, 67, 89};

        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int num : arr) {

            if (num > largest) {
                second = largest;
                largest = num;
            }
            else if (num > second && num < largest) {
                second = num;
            }
        }

        if (second == Integer.MIN_VALUE)
            System.out.println("No second largest element");
        else
            System.out.println("Second largest: " + second);
    }
}
