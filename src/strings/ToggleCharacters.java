package strings;

import java.util.Scanner;

// Syllabus Class 32: Toggle matlab chhota letter bada, bada letter chhota
// Example: "AcgDfD" -> "aCGdFd"
public class ToggleCharacters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string (only alphabets): ");
        String str = sc.nextLine();

        String ans = "";
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                ans = ans + Character.toUpperCase(ch);
            } else if (ch >= 'A' && ch <= 'Z') {
                ans = ans + Character.toLowerCase(ch);
            } else {
                ans = ans + ch;
            }
        }
        System.out.println(ans);
    }
}
