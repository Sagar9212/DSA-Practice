// Find the first repeating lowercase alphabet in a string

import java.util.Scanner;
public class FirstRepeatingCharacter {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String input = sc.nextLine();
            int[] charCount = new int[26];
            for (int i = 0; i < input.length(); i++) {
                char currentChar = input.charAt(i);
                if (Character.isLowerCase(currentChar)) {
                    charCount[currentChar - 'a']++;
                }
            }
            for (int i = 0; i < input.length(); i++) {
                char currentChar = input.charAt(i);
                if (Character.isLowerCase(currentChar) && charCount[currentChar - 'a'] > 1) {
                    System.out.println(currentChar);
                    return;
                }
            }
            System.out.println("No repeating character found.");
        }
    }
}