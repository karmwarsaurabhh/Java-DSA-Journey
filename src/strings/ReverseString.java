package strings;

import java.util.Scanner;

// Syllabus Class 31: String ko reverse karke print karo
public class ReverseString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        String rev = "";
        // peeche se aage tak character jodo
        for (int i = str.length() - 1; i >= 0; i--) {
            rev = rev + str.charAt(i);
        }
        System.out.println("Reversed: " + rev);
    }
}
