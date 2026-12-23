// Count vowels and consonants in a string

import java.util.Scanner;
public class CountVowelsConsonants {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter a string: ");
            String input = sc.nextLine().toLowerCase();
            int vowels = 0;
            int consonants = 0;
            for (int i = 0; i < input.length(); i++) {
                char c = input.charAt(i);
                if (c >= 'a' && c <= 'z') {
                    if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                        vowels++;
                    } else {
                        consonants++;
                    }
                }
            }
            System.out.println("Vowels=" + vowels + ", Consonants=" + consonants);
        }
    }
}