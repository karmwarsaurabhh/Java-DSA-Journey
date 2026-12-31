package patterns;

import java.util.Scanner;

public class stars {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i =1;i<=n;i++){  //rows ke liye
            for (int j=1;j<=n-i+1;j++){ //stars ke liye
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
