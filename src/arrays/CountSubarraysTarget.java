package arrays;

// Count subarrays jinka sum target ke barabar hai
// Brute force: har start index se aage badhte hue sum jodte jao
// Example: [1,2,3,7,5], target 12 -> [2,3,7] aur [7,5] -> jawab 2
public class CountSubarraysTarget {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 7, 5};
        int target = 12;

        int count = 0;
        for (int i = 0; i < nums.length; i++) {   // subarray ka start
            int sum = 0;
            for (int j = i; j < nums.length; j++) { // subarray ka end
                sum += nums[j];
                if (sum == target) {
                    count++;
                }
            }
        }

        System.out.println("Subarrays with sum " + target + " = " + count);
    }
}
