package collections;

import java.util.HashSet;

// Syllabus Class 37: Collection API - Set
// Set mein duplicate element nahi rehta, order ki guarantee bhi nahi hoti
public class HashSetDemo {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();

        set.add(10);
        set.add(20);
        set.add(30);
        set.add(10); // duplicate hai, dobara nahi judega
        set.add(20); // ye bhi nahi judega

        System.out.println(set); // sirf 10, 20, 30 dikhenge (order alag ho sakta hai)
        System.out.println("Size: " + set.size()); // 3

        // contains - O(1) mein check ho jata hai, yahi Set ki taakat hai
        System.out.println("20 hai? " + set.contains(20));
        System.out.println("50 hai? " + set.contains(50));

        set.remove(20);
        System.out.println("Remove ke baad: " + set);

        // Array ke duplicate hatane ka asaan tareeka
        int[] arr = {1, 2, 2, 3, 3, 3, 4};
        HashSet<Integer> unique = new HashSet<>();
        for (int num : arr) {
            unique.add(num);
        }
        System.out.println("Unique elements: " + unique);
    }
}
