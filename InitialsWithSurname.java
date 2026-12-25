// Print initials of a name with the surname displayed in full

import java.util.Scanner;
public class InitialsWithSurname {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String name = sc.nextLine();
            String initialsWithSurname = getInitialsWithSurname(name);
            System.out.println(initialsWithSurname);
        }
    }
    private static String getInitialsWithSurname(String name) {
        String[] words = name.split(" ");
        StringBuilder initials = new StringBuilder();
        for (int i = 0; i < words.length - 1; i++) {
            if (!words[i].isEmpty()) {
                initials.append(Character.toUpperCase(words[i].charAt(0))).append(".");
            }
        }
        if (words.length > 0) {
            initials.append(" ").append(words[words.length - 1]);
        }
        return initials.toString();
    }
}