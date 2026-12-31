package strings;

import java.util.Scanner;

// Syllabus Class 31: String ke har character ko alag line mein print karo
public class SeparateCharacters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        // charAt(i) se ek-ek character nikaalo
        for (int i = 0; i < str.length(); i++) {
            System.out.println(str.charAt(i));
        }
    }
}
