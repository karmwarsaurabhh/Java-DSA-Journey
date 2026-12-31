package collections;

import java.util.HashMap;

// LeetCode 1748: Sum of Unique Elements
// Jo element sirf ek baar aaya hai, unka sum batao
public class SumOfUniqueElements {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 2};

        // Pehle har number ki frequency ginno
        HashMap<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        // Jinki frequency 1 hai, unhe jodo
        int sum = 0;
        for (int num : freq.keySet()) {
            if (freq.get(num) == 1) {
                sum = sum + num;
            }
        }
        System.out.println(sum); // Output: 4 (1 + 3)
    }
}
