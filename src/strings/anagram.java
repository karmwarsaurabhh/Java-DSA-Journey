package strings;
import java.util.Scanner;
import java.util.Arrays;

public class anagram {
    public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter first string: ");
            String s1 = sc.nextLine();

            System.out.print("Enter second string: ");
            String s2 = sc.nextLine();

            s1 = s1.toLowerCase();
            s2 = s2.toLowerCase();

            if (s1.length() != s2.length()) {
                System.out.println("Not Anagram");
            }
            else {


                char[] arr1 = s1.toCharArray();
                char[] arr2 = s2.toCharArray();

                // Sort arrays
                Arrays.sort(arr1);
                Arrays.sort(arr2);

                // Compare arrays
                if (Arrays.equals(arr1, arr2)) {
                    System.out.println("Strings are Anagram");
                }
                else {
                    System.out.println("Strings are Not Anagram");
                }
            }

            sc.close();
        }
    }


