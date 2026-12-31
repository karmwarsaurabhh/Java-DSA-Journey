package arrays;

import java.util.Arrays;
import java.util.Scanner;
public class greatestArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] arr = {15,13,20,99,1};
        System.out.println(Arrays.toString(arr));
        int max= 0 ;
        int index =0;
        // take any element from array in the max
        //int max= arr[o];
        for (int i = 0;i<arr.length;i++){
            if (arr[i]>max){
                max = arr[i];
               index = i;
            }
        }
        System.out.println(max+" "+index);
    }
}
