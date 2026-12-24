// Count frequency of a given character in a string

import java.util.Scanner;
public class CharacterFrequency {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String input = sc.nextLine();
            char character = sc.nextLine().charAt(0);
            int frequency = 0;
            for (int i = 0; i < input.length(); i++) {
                if (input.charAt(i) == character) {
                    frequency++;
                }
            }
            System.out.println(frequency);
        }
    }
}