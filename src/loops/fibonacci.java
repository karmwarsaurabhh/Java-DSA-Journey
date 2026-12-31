package loops;

import java.util.Scanner;

public class fibonacci {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no. of Terms: ");

        int n = sc.nextInt();
        int f = 0;
        int s = 1;

        for (int i = 1; i<=n;i++) {
            System.out.print(f+ " ");
            int t = f + s;
            f = s;
            s = t;
        }


    }
}





