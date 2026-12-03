

class Main1 {
    public static void main(String[] args) {

        String s = "swiss";

        int[] count = new int[256];

        for (char ch : s.toCharArray()) {
            count[ch]++;
        }

        for (char ch : s.toCharArray()) {
            if (count[ch] == 1) {
                System.out.println("First non-repeating: " + ch);
                return;
            }
        }

        System.out.println("No non-repeating character");
    }
}
