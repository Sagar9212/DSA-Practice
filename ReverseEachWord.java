// Reverse each word in a sentence without changing the word order

import java.util.Scanner;
public class ReverseEachWord {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String sentence = sc.nextLine();
            String reversedSentence = reverseEachWord(sentence);
            System.out.println(reversedSentence);
        }
    }
    private static String reverseEachWord(String sentence) {
        String[] words = sentence.split(" ");
        StringBuilder reversedSentence = new StringBuilder();
        for (String word : words) {
            String reversedWord = new StringBuilder(word).reverse().toString();
            reversedSentence.append(reversedWord).append(" ");
        }
        return reversedSentence.toString().trim();
    }
}