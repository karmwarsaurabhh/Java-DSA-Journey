package loops;

import java.util.Scanner;

public class doWhile01 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i;
        do {
            System.out.println("hello world");
            i = sc.nextInt();
            i++;
        }while (i<5);

    }
}
