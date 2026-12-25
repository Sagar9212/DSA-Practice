// Print all sub-strings of a string

import java.util.Scanner;
public class AllSubstrings {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String input = sc.nextLine();
            printAllSubstrings(input);
        }
    }
    private static void printAllSubstrings(String str) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            for (int j = i + 1; j <= str.length(); j++) {
                result.append(str, i, j).append(",");
            }
        }
        if (result.length() > 0) {
            result.setLength(result.length() - 1);
        }
        System.out.println(result.toString());
    }
}