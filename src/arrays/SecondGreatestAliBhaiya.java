package arrays;

import java.util.Scanner;

public class SecondGreatestAliBhaiya {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int []arr = {3,8,5,12,23,17,9};
        int greatest = arr[0];
        int secondgreatest = arr[1];
        for (int i = 2; i < arr.length-1; i++){
            if (arr[i] > greatest){
                secondgreatest = greatest;
                greatest = arr[i];
            }else if (arr[i] > secondgreatest && arr[i]<greatest){
                secondgreatest = arr[i];
            }
        }
        System.out.println("The greatest number is " + greatest);
        System.out.println("The second greatest number is " + secondgreatest);
    }
}
