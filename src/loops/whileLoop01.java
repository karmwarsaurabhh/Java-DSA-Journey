package loops;

import java.util.Scanner;
public class whileLoop01 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = 0;
        int n = sc.nextInt();
       while (i<=n){
           System.out.print(i + " ");
           i++;
       }
    }
}