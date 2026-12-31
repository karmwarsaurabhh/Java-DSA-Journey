package loops;

import java.util.Scanner;

public class randomNo {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int compNumber = ((int)(Math.random()*100)+1);
        int user;
        int attempts = 5;
        while (true){
            if (attempts==0) break;
            System.out.println("Guess the number from 1 to 100.");
            System.out.println(" Attempts left = "+attempts);
            user = sc.nextInt();
            if (user == compNumber){

            }
        }


    }
}
