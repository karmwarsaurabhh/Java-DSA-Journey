package loops;

import java.util.Scanner;

public class newPrime {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();

        if (n>=1) System.out.println("Not a Prime no");
        else if(n==2) System.out.println("Prime no.");
        else if (n%2==0) System.out.println("not prime");
        else {
            boolean isPrime = true;
            for (int i=3;i<=Math.sqrt(n);i+=2) {
                if (n%i==0){
                    isPrime =false;
                    break;

                }
            }
             if (isPrime) System.out.println("prime no.");
             else System.out.println("not prime");
        }

    }
}
