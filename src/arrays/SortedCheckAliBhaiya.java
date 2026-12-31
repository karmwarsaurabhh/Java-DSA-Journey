package arrays;

import java.util.Scanner;

public class SortedCheckAliBhaiya {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int []arr = {10,40,20,30,60,50};
        boolean isSorted = true;
        for(int i = 0; i < arr.length-1; i++){
            if (arr[i+1] < arr[1]){
                isSorted = false;
                break;
            }
        }if(isSorted){
            System.out.println("Sorted array");
        }else {
            System.out.println("Not sorted");
        }
    }
}
