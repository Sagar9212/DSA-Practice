// Check if two strings are anagrams of each other

import java.util.Arrays;
import java.util.Scanner;
public class AnagramStrings {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String str1 = sc.nextLine();
            String str2 = sc.nextLine();
            if (areAnagrams(str1, str2)) {
                System.out.println("Anagrams");
            } else {
                System.out.println("Not anagrams");
            }
        }
    }
    private static boolean areAnagrams(String str1, String str2) {
        if (str1.length() != str2.length()) {
            return false;
        }
        char[] charArray1 = str1.toCharArray();
        char[] charArray2 = str2.toCharArray();
        Arrays.sort(charArray1);
        Arrays.sort(charArray2);
        return Arrays.equals(charArray1, charArray2);
    }
}