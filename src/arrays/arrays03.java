package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class arrays03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += nums[i];
        }
        float mean = (float) sum / n ;
        System.out.println(Arrays.toString(nums));
        System.out.println("sum :" + sum);
        System.out.println("mean :" + mean);

    }
}
