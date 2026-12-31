package loops;

import java.util.Scanner;

// Number ko reverse karo aur palindrome check karo
// Reverse banane ka formula: rev = rev * 10 + digit
public class ReverseNumberPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int rev = 0;
        int copy = n;
        while (copy > 0) {
            int digit = copy % 10;
            rev = rev * 10 + digit;
            copy = copy / 10;
        }

        System.out.println("Reverse = " + rev);
        if (rev == n) {
            System.out.println(n + " is Palindrome");
        } else {
            System.out.println(n + " is Not Palindrome");
        }
    }
}
