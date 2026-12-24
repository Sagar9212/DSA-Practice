// Remove all vowels from a string

import java.util.Scanner;
public class RemoveVowels {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String input = sc.nextLine();
            StringBuilder resultString = new StringBuilder();
            for (int i = 0; i < input.length(); i++) {
                char currentChar = input.charAt(i);
                if (!isVowel(currentChar)) {
                    resultString.append(currentChar);
                }
            }
            System.out.println(resultString.toString());
        }
    }
    private static boolean isVowel(char c) {
        return "AEIOUaeiou".indexOf(c) != -1;
    }
}