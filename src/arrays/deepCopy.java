package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class deepCopy {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] nums = {10,20,30,40,50};
        int [] temp = Arrays.copyOf(nums,nums.length);
        for(int i=0;i<nums.length;i++){
            temp[i] =nums[i];
        }
        System.out.println(Arrays.toString(temp));
        System.out.println(Arrays.toString(nums));
    }
}
