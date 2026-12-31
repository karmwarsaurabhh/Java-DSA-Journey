package patterns;

import java.util.Scanner;

// Right Triangle (Star)
// *
// * *
// * * *
// Row i mein i stars hote hain
public class RightTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {          // rows
            for (int j = 1; j <= i; j++) {      // stars
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
