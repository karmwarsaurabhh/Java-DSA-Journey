package loops;

import java.util.Scanner;

public class doWhile02 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int op,num1,num2 ;
        //do {
            System.out.println("Enter 1 for addition\n" +
                    "Enter 2 for substraction\n"+
                    "Enter 3 for multiplication\n"+
                    "Enter 4 for division\n"+
                    "Enter 5 for exit\n");
            op = sc.nextInt();
            switch (op){
                case 1 ->{
                    System.out.println("addition");
                    num1 = sc.nextInt();
                    num2 = sc.nextInt();
                    System.out.println(num1+num2);
                }
            }
       // }while ()





    }
}
