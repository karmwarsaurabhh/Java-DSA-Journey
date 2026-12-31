package strings;

import java.util.Arrays;
import java.util.Scanner;

// Syllabus Class 33: Sentence ke words ko dictionary order (lexicographically) mein sort karo
public class SortWordsOfSentence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        String[] words = sentence.split(" ");
        Arrays.sort(words); // String array dictionary order mein sort hota hai

        // words ko space jod kar wapas sentence banao
        System.out.println(String.join(" ", words));
    }
}
