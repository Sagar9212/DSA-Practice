// Write a program to take a string s as input. The task is to find the length of the longest substring without repeating characters. Print the length as output.

import java.util.HashSet;
import java.util.Scanner;
public class LongestSubstringWithoutRepeating {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String s = sc.nextLine();
            int result = longestSubstring(s);
            System.out.println(result);
        }
    }
    public static int longestSubstring(String s) {
        HashSet<Character> set = new HashSet<>();
        int left = 0;
        int maxLength = 0;
        for (int right = 0; right < s.length(); right++) {
            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }
            set.add(s.charAt(right));
            maxLength = Math.max(maxLength, right - left + 1);
        }
        return maxLength;
    }
}