package patterns;

import java.util.Scanner;

// Pattern X (n odd hona chahiye)
// *   *
//   *
// *   *
// Star wahan lagta hai jahan i == j (main diagonal) ya i + j == n + 1 (dusri diagonal)
public class PatternX {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n (odd number): ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (i == j || i + j == n + 1) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
