// Count characters in a string without using built-in length functions

import java.util.Scanner;
public class CountStringCharacters {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String input = sc.nextLine();
            int count = countCharacters(input);
            System.out.println(count);
        }
    }
    public static int countCharacters(String str) {
        int count = 0;
        for (char ch : str.toCharArray()) {
            count++;
        }
        return count;
    }
}