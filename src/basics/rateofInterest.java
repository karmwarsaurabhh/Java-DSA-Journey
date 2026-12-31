package basics;

import java.util.Scanner;

public class rateofInterest {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter principle");
        int p = sc.nextInt();

        System.out.println("Enter Rate of interest");
        double r = sc.nextDouble();

        System.out.println("Enter Time");
        double t = sc.nextDouble();

        double A = p*Math.pow(1+(r/100),t);
        System.out.println("CI: " + A);
        double a = A-p;
        System.out.println("Amount: " + a);
    }
}
