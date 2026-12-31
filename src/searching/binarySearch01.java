package searching;

import java.util.Scanner;

public class binarySearch01 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int []arr = {1,2,3,4,5,6,7};
        int start = 0;
        int end = arr.length-1;
        int index = -1;
        int target = 9;
        while (start <= end) {
            int mid = (start +end)/2;
            if (target > arr[mid]) {
                start = mid+1;
            }else if (target < arr[mid]) {
                end = mid-1;
            }else  {
                index = mid;
                break;
            }
        }
        System.out.println(index);

        }
    }

