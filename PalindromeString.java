// Check if a string is a palindrome

import java.util.Scanner;
public class PalindromeString {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String input = sc.nextLine();
            boolean isPalindrome = checkPalindrome(input);
            System.out.println(isPalindrome ? "The string is a palindrome." : "The string is not a palindrome.");
        }
    }
    public static boolean checkPalindrome(String str) {
        int left = 0;
        int right = str.length() - 1;
        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}