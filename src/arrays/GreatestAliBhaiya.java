package arrays;

import java.util.Scanner;

public class GreatestAliBhaiya {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {3, 8, 5, 12, 23, 17, 9};
        int temp =0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > arr[i+1]) {
                 temp = arr[i];
            }else if (arr[i] < arr[i+1]){
                temp = arr[i+1];
            }

        }System.out.println(temp);

    }
}