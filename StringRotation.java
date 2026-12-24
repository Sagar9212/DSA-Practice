// Check if one string is a rotation of another

import java.util.Scanner;
public class StringRotation {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String str1 = sc.nextLine();
            String str2 = sc.nextLine();
            if (isRotation(str1, str2)) {
                System.out.println("Rotation");
            } else {
                System.out.println("Not rotation");
            }
        }
    }
    private static boolean isRotation(String str1, String str2) {
        if (str1.length() != str2.length()) {
            return false;
        }
        String concatenated = str1 + str1;
        return concatenated.contains(str2);
    }
}