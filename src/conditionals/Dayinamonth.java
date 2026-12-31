package conditionals;

import java.util.Scanner;

public class Dayinamonth {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number");
        int num = sc.nextInt();

        if (num == 1||num ==3|| num ==5||num==7||num==8||num==10||num==12){
            System.out.println("No of days = 31");
        }else if(num ==4|| num ==6||num==9||num==11){
            System.out.println("Number of days = 30");
        }else if(num == 2){
            System.out.println("Number of days = 28");

        }else {
            System.out.println("incorrect");
        }

    }
}
