package conditionals;

import java.util.Scanner;

public class disc02 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("are you a member: true/false ");
        boolean member= sc.nextBoolean();
        System.out.println("Enter your bill amount: ");
        int amt= sc.nextInt();
        int disc = sc.nextInt();

        if (member) {
            if (amt<=500) disc = 10;

        }
    }
}
