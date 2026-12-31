package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class rightRotbyk {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {10, 20, 30, 40, 50, 60};
        System.out.println(Arrays.toString(arr));
        System.out.println("Enter the value of k: ");
        int k = sc.nextInt();

        for (int i = 0; i < k; i++) {
            int temp = arr[arr.length-1];
            for (int j = arr.length-1; j > 0 ; j--) {
                arr[j] = arr[j - 1];
            }
            arr[0] = temp;
        }
        System.out.println(Arrays.toString(arr));
    }
}
