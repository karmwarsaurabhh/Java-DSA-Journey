package strings;

import java.util.Scanner;

// Syllabus Class 32: Vowels, consonants aur spaces ginna
public class CountVowelsConsonantsSpaces {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine().toLowerCase();

        int vowels = 0, consonants = 0, spaces = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                vowels++;
            } else if (ch >= 'a' && ch <= 'z') {
                consonants++;
            } else if (ch == ' ') {
                spaces++;
            }
            // digit ya special character ignore hoga
        }
        System.out.println("Vowels: " + vowels + ", Consonants: " + consonants + ", Spaces: " + spaces);
    }
}
