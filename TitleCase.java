// Write a program to take a string input. Change it to Title Case.

import java.util.Scanner;
public class TitleCase {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String str = sc.nextLine();
            String result = convertToTitleCase(str);
            System.out.println(result);
        }
    }
    public static String convertToTitleCase(String str) {
        String[] words = str.split(" ");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            if (!word.isEmpty()) {
                result.append(Character.toUpperCase(word.charAt(0)));
                result.append(word.substring(1));
                result.append(" ");
            }
        }
        return result.toString().trim();
    }
}