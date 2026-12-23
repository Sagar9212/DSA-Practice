// Convert a lowercase string to uppercase without using built-in functions

import java.util.Scanner;
public class LowercaseToUppercase {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter a lowercase string: ");
            String input = sc.nextLine();
            StringBuilder uppercaseString = new StringBuilder();
            for (int i = 0; i < input.length(); i++) {
                char ch = input.charAt(i);
                if (ch >= 'a' && ch <= 'z') {
                uppercaseString.append((char)(ch - 32));
            } else {
                uppercaseString.append(ch);
            }
        }
        System.out.println("Uppercase string: " + uppercaseString.toString());
        }
    }
}