// Toggle case of each character in a string

import java.util.Scanner;
public class ToggleCase {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String input = sc.nextLine();
            StringBuilder toggledString = new StringBuilder();
            for (int i = 0; i < input.length(); i++) {
                char currentChar = input.charAt(i);
                if (Character.isUpperCase(currentChar)) {
                    toggledString.append(Character.toLowerCase(currentChar));
                } else if (Character.isLowerCase(currentChar)) {
                    toggledString.append(Character.toUpperCase(currentChar));
                } else {
                    toggledString.append(currentChar);
                }
            }
            System.out.println(toggledString.toString());
        }
    }
}