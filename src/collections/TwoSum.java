package collections;

import java.util.Arrays;
import java.util.HashMap;

// LeetCode 1: Two Sum
// Array mein do numbers ke index batao jinka sum target ke barabar ho
// HashMap approach: O(n) time, brute force O(n^2) se behtar
public class TwoSum {
    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 9;

        // Map mein number -> uska index rakhenge
        HashMap<Integer, Integer> map = new HashMap<>();
        int[] ans = new int[2];

        for (int i = 0; i < nums.length; i++) {
            int need = target - nums[i]; // humein ye wala number chahiye
            if (map.containsKey(need)) {
                // mil gaya! need ka index aur current index hi jawab hai
                ans[0] = map.get(need);
                ans[1] = i;
                break;
            }
            map.put(nums[i], i);
        }
        System.out.println(Arrays.toString(ans)); // Output: [0, 1]
    }
}
