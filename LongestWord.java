// Find the longest word in a sentence

import java.util.Scanner;
public class LongestWord {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String sentence = sc.nextLine();
            String longestWord = findLongestWord(sentence);
            System.out.println(longestWord);
        }
    }
    private static String findLongestWord(String sentence) {
        String[] words = sentence.split(" ");
        String longestWord = "";
        for (String word : words) {
            if (word.length() > longestWord.length()) {
                longestWord = word;
            }
        }
        return longestWord;
    }
}