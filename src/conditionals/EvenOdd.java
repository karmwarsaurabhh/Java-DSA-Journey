package conditionals;

import java.util.Scanner;

public class EvenOdd {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number");
        int num = sc.nextInt();


        if(num % 2 == 1) {
            System.out.println("odd");
        }else System.out.println("even");


    }
}
