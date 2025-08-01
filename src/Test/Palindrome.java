package Test;

public class Palindrome {

    public static void main(String[] args) {
        String str = "Malayalam";

        // Normalize case
        str = str.toLowerCase();

        boolean isPalindrome = true;
        int n = str.length();

        for (int i = 0; i < n / 2; i++) {
            if (str.charAt(i) != str.charAt(n - 1 - i)) {
                System.out.println("Mismatch at index " + i + ": " + str.charAt(i) + " != " + str.charAt(n - 1 - i));
                isPalindrome = false;
                break;
            }
        }

        if (isPalindrome) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a Palindrome");
        }
    }
}
