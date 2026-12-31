package searching;

import java.util.Scanner;

public class LinearSearch01 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] arr = {10,20,30,40,50,60,70,80,90,100};
        System.out.println("Enter a key");
        int n = sc.nextInt();
        int index = -1;
        for (int i = 0 ; i < n ; i++) {
            if (arr[i] == n) {
                n = arr[i];
                break;
            }System.out.println(n);
        }

    }
}
