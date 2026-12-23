// Print each character of a string on a new line

import java.util.Scanner;
public class PrintStringCharacters {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        System.out.print("Enter a string: ");
        String input = sc.nextLine();
        System.out.println("Characters in the string:");
        for (int i = 0; i < input.length(); i++) {
            System.out.println(input.charAt(i));
        }
        }
    }
}