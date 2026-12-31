package methods;

import java.util.Arrays;

// Java hamesha pass-by-value hai.
// Primitive ki copy jaati hai, isliye original nahi badalta.
// Array ka reference copy hota hai, isliye method ke andar array badlo
// toh bahar bhi badla hua dikhega (dono ek hi array ko point karte hain).
public class PassByValueDemo {

    static void changePrimitive(int x) {
        x = 100; // sirf copy badli
    }

    static void changeArray(int[] arr) {
        arr[0] = 100; // asli array badal gaya
    }

    public static void main(String[] args) {
        int a = 10;
        changePrimitive(a);
        System.out.println("Primitive a after method: " + a); // 10 hi rahega

        int[] nums = {10, 20, 30};
        changeArray(nums);
        System.out.println("Array after method: " + Arrays.toString(nums)); // [100, 20, 30]
    }
}
