package conditionals;

import java.util.Scanner;

public class discounts {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("are you a member: true/false ");
        boolean member = sc.nextBoolean();
        System.out.println("Enter your bill amount: ");
        double amt = sc.nextInt();
        double disc =0;
        double finalamt = 0;

        if (amt <= 500) {
            disc = 0;
        } else if (amt <= 1000) {
            disc = 5;
        } else if (amt <= 2000) {
            disc = 10;
        } else {
            disc = 15;
        }if (member) disc += 5;

        finalamt = (amt - (disc * amt) / 100);
        System.out.println("Your discounted bill is = " + finalamt);
    }
}
