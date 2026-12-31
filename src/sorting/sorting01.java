package sorting;
import java.util.Arrays;
import java.util.Scanner;

public class sorting01 {
        public static void main(String[] args) {

            int[] arr = {10, 348, 3497, 34, 497, 487};

            for (int i = 0; i < arr.length - 1; i++) {
                int min = i;

                for (int j = i + 1; j < arr.length; j++) {
                    if (arr[j] < arr[min]) {
                        min = j;
                    }
                }

                int temp = arr[i];
                arr[i] = arr[min];
                arr[min] = temp;
            }

            System.out.println(Arrays.toString(arr));
        }
    }
