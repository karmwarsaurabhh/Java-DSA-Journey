package conditionals;

import java.util.Scanner;

public class ternaryOperators01 {
    static void main(String[] args) {
        Scanner sc =new Scanner(System.in);

        System.out.println("Enter Your age");
        int age = sc.nextInt();
        String ans = (age>=18)? "You are a Valid Voter": "Invalid Voter";

        System.out.println(ans);
        String a = (20>10)?((18>20)?"Valid":"Invalid"):"condition false";


    }


}
