package sorting;

import java.util.Arrays;

// Bubble Sort: paas-paas wale elements compare karo,
// bada wala peeche dhakelo. Har pass mein sabse bada element
// apni sahi jagah (end) par pahunch jata hai. Time: O(n^2)
public class BubbleSort {
    public static void main(String[] args) {
        int[] nums = {4, 3, 6, 7, 11, 9};
        System.out.println("Before: " + Arrays.toString(nums));

        int n = nums.length;
        for (int i = 0; i < n - 1; i++) {              // passes
            for (int j = 0; j < n - 1 - i; j++) {      // compare adjacent
                if (nums[j] > nums[j + 1]) {
                    // swap
                    int temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                }
            }
        }

        System.out.println("After:  " + Arrays.toString(nums));
    }
}
