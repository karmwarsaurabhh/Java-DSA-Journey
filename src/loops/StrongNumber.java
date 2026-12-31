package loops;

import java.util.Scanner;

// Strong number: har digit ke factorial ka sum = number khud
// Example: 145 = 1! + 4! + 5! = 1 + 24 + 120 = 145
public class StrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int sum = 0;
        int copy = n;
        while (copy > 0) {
            int digit = copy % 10;
            // digit ka factorial nikalo
            int fact = 1;
            for (int i = 1; i <= digit; i++) {
                fact = fact * i;
            }
            sum = sum + fact;
            copy = copy / 10;
        }

        if (sum == n) {
            System.out.println(n + " is a Strong Number");
        } else {
            System.out.println(n + " is not a Strong Number");
        }
    }
}
