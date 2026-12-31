package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class ReverseAliBhaiya {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int []arr = {10,20,30,40,50};
        int [] temp = new int [arr.length];

        for (int i = 0; i < arr.length; i++){
            for (int j= arr.length-1; j>0 ;j--){
                temp[j] = arr[i];
            }
        }
        System.out.println(Arrays.toString(temp));
    }
}
