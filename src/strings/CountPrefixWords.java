package strings;

// LeetCode 2185: Counting Words With a Given Prefix
// Kitne words diye gaye prefix se shuru hote hain, woh ginna hai
public class CountPrefixWords {
    public static void main(String[] args) {
        String[] words = {"pay", "attire", "practice", "attend"};
        String pref = "at";

        int count = 0;
        for (String word : words) {
            // startsWith check karta hai word pref se shuru hota hai ya nahi
            if (word.startsWith(pref)) {
                count++;
            }
        }
        System.out.println(count); // Output: 2 (attire, attend)
    }
}
