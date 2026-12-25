// Print the initials of a name

import java.util.Scanner;
public class NameInitials {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String name = sc.nextLine();
            String initials = getInitials(name);
            System.out.println(initials);
        }
    }
    private static String getInitials(String name) {
        String[] words = name.split(" ");
        StringBuilder initials = new StringBuilder();
        for (String word : words) {
            if (!word.isEmpty()) {
                initials.append(Character.toUpperCase(word.charAt(0))).append(".");
            }
        }
        return initials.toString();
    }
}