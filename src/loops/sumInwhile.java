package loops;

import java.util.Scanner;

public class sumInwhile {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        int sum=0;
        int a=0;
        while (a>=n) {
           sum=sum+n;
           n++;
            System.out.println(sum);
        }

    }
}
