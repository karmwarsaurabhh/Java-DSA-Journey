package loops;

import java.util.Scanner;

// Number ke digits ka sum. Trick: % 10 se last digit, / 10 se number chhota
public class SumOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int sum = 0;
        int copy = n;
        while (copy > 0) {
            int digit = copy % 10; // last digit nikalo
            sum = sum + digit;
            copy = copy / 10;      // last digit hata do
        }
        System.out.println("Sum of digits of " + n + " is " + sum);
    }
}
