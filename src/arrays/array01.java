package arrays;

import java.util.Scanner;

public class array01 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int [] arr = new int[5];
        arr[0]= 12;
        arr[1] = 13;
        arr[2] = 14;
        arr[3] = 15;
        arr[4] = 16;
        System.out.println(arr[0]);
        System.out.println(arr[1]);
        System.out.println(arr[2]);
        System.out.println(arr[3]);
        System.out.println(arr[4]);
        arr[0]=90;
        System.out.println(arr[0]);
        System.out.println(arr.length);
        System.out.println(arr[5]);

    }
}
