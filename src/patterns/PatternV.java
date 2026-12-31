package patterns;

import java.util.Scanner;

// Pattern V (n odd hona chahiye)
// *       *
//   *   *
//     *
// V ki do baahuein: j == i (left) aur i + j == n + 1 (right), sirf upar wala aadha hissa
public class PatternV {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n (odd number): ");
        int n = sc.nextInt();

        int rows = (n + 1) / 2; // V ki height
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= n; j++) {
                if (j == i || i + j == n + 1) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
