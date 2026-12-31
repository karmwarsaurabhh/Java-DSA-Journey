package collections;

import java.util.HashSet;

// LeetCode 771: Jewels and Stones
// jewels mein jo characters hain woh "jewel" type hain,
// stones mein ginno kitne stones jewel hain
public class JewelsAndStones {
    public static void main(String[] args) {
        String jewels = "aA";
        String stones = "aAAbbbb";

        // Jewels ko set mein daal do, phir check karna O(1) ho jayega
        HashSet<Character> jewelSet = new HashSet<>();
        for (int i = 0; i < jewels.length(); i++) {
            jewelSet.add(jewels.charAt(i));
        }

        int count = 0;
        for (int i = 0; i < stones.length(); i++) {
            if (jewelSet.contains(stones.charAt(i))) {
                count++;
            }
        }
        System.out.println(count); // Output: 3
    }
}
