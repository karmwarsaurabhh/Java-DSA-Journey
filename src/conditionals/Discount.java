package conditionals;

import java.util.Scanner;

public class Discount {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter the Amount");
        int a = sc.nextInt();

        if (a <5000) {
            int disAmt = (0 * a) / 100;
            System.out.println(a - disAmt);
        }else if (a>=5000 && a<7000){
            int disAmt = (5*a)/100;
            System.out.println(a - disAmt);
        } else if (a>=7001 && a<=9000) {
            int disAmt = (10*a)/100;
            System.out.println(a-disAmt);
        } else if (a>=9000) {
            int disAmt =(20*a)/100;
            System.out.println(a-disAmt);
        }


    }
}