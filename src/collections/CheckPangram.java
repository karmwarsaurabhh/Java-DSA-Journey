package collections;

import java.util.HashSet;

// LeetCode 1832: Check if the Sentence Is Pangram
// Pangram = sentence mein a se z tak saare 26 letters kam se kam ek baar aayein
public class CheckPangram {
    public static void main(String[] args) {
        String sentence = "thequickbrownfoxjumpsoverthelazydog";

        // Saare characters set mein daalo, duplicate apne aap hat jayenge
        HashSet<Character> set = new HashSet<>();
        for (int i = 0; i < sentence.length(); i++) {
            set.add(sentence.charAt(i));
        }

        // Set ka size 26 hai matlab saare letters maujood hain
        System.out.println(set.size() == 26); // Output: true
    }
}
