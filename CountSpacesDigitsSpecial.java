// Count spaces, digits, and special characters in a string

import java.util.Scanner;
public class CountSpacesDigitsSpecial {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String input = sc.nextLine();
            int spaces = 0, digits = 0, special = 0;
            for (char ch : input.toCharArray()) {
                if (Character.isWhitespace(ch)) {
                    spaces++;
                } else if (Character.isDigit(ch)) {
                    digits++;
                } else if (!Character.isLetter(ch)) {
                    special++;
                }
            }
            System.out.println("Spaces=" + spaces + ", Digits=" + digits + ", Special=" + special);
        }
    }
}