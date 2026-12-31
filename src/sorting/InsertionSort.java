package sorting;

import java.util.Arrays;

// Insertion Sort: jaise taash ke patte haath mein jamate hain.
// Har element ko uthao aur peeche sorted hisse mein sahi jagah ghusao.
// Time: O(n^2), lekin lagbhag sorted array par bahut tez.
public class InsertionSort {
    public static void main(String[] args) {
        int[] nums = {4, 3, 6, 7, 11, 9};
        System.out.println("Before: " + Arrays.toString(nums));

        int n = nums.length;
        for (int i = 1; i < n; i++) {
            int key = nums[i];       // uthaya hua element
            int j = i - 1;
            // key se bade elements ko ek jagah peeche khiskao
            while (j >= 0 && nums[j] > key) {
                nums[j + 1] = nums[j];
                j--;
            }
            nums[j + 1] = key;       // sahi jagah par rakh do
        }

        System.out.println("After:  " + Arrays.toString(nums));
    }
}
