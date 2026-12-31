package conditionals;

import java.util.Scanner;

public class GenderCheck {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char gender = sc.next().charAt(0);

        if (gender == 'M' || gender == 'm'){
            System.out.println("Male");
        }else if (gender == 'F' || gender == 'f'){
            System.out.println("Female");
        }else
        System.out.println("Not ");
    }
}
