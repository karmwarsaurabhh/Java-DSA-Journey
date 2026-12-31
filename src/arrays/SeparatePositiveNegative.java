package arrays;

import java.util.Arrays;

// Positive numbers left mein, negative right mein (order maintain karna zaroori nahi)
// Two pointer trick: left se negative dhoondo, right se positive, dono ko swap kar do
public class SeparatePositiveNegative {
    public static void main(String[] args) {
        int[] nums = {-1, 2, -3, -4, 5};
        System.out.println("Before: " + Arrays.toString(nums));

        int left = 0;
        int right = nums.length - 1;
        while (left < right) {
            // left wala pehle se positive hai, aage badho
            while (left < right && nums[left] > 0) {
                left++;
            }
            // right wala pehle se negative hai, peeche aao
            while (left < right && nums[right] < 0) {
                right--;
            }
            // ab left par negative aur right par positive hai, swap karo
            if (left < right) {
                int temp = nums[left];
                nums[left] = nums[right];
                nums[right] = temp;
                left++;
                right--;
            }
        }

        System.out.println("After:  " + Arrays.toString(nums));
    }
}
