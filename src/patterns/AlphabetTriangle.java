package patterns;

import java.util.Scanner;

// Alphabet Triangle
// A
// A B
// A B C
// 'A' + 0 = A, 'A' + 1 = B ... char par number add karne se agla letter milta hai
public class AlphabetTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print((char) ('A' + j) + " ");
            }
            System.out.println();
        }
    }
}
