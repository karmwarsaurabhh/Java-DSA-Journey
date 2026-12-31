package strings;

import java.util.Scanner;

// Syllabus Class 33: Sentence ko words mein todo,
// har word alag line mein pehla letter capital karke print karo
public class SplitAndCapitalise {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        // split(" ") space par tod kar words ka array deta hai
        String[] words = sentence.split(" ");

        for (String word : words) {
            if (word.length() == 0) continue;
            // pehla letter capital + baaki word jaisa hai
            String capitalised = Character.toUpperCase(word.charAt(0)) + word.substring(1);
            System.out.println(capitalised);
        }
    }
}
