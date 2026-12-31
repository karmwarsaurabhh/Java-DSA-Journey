package basics;

import java.util.Scanner;

public class Day01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Your age");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Your Name");
        String name = sc.nextLine();


        System.out.println("My name is "+ name + " and age is "+ age);
    }
}
