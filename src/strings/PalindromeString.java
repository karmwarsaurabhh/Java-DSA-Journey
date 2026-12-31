package strings;

import java.util.Scanner;

// Syllabus Class 31: String palindrome hai ya nahi check karo
// Palindrome = ulta padho toh bhi wahi, jaise "madam"
public class PalindromeString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        // two pointer: ek shuru se, ek aakhir se
        int i = 0;
        int j = str.length() - 1;
        boolean isPalindrome = true;

        while (i < j) {
            if (str.charAt(i) != str.charAt(j)) {
                isPalindrome = false;
                break;
            }
            i++;
            j--;
        }
        System.out.println(isPalindrome);
    }
}
