package collections;

import java.util.ArrayList;

// Syllabus Class 37: Collection API - List
// ArrayList array jaisi hai lekin size apne aap badhta-ghatta hai
public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();

        // add - aakhir mein jodo
        names.add("Saurabh");
        names.add("Piyush");
        names.add("Aman");
        System.out.println(names); // [Saurabh, Piyush, Aman]

        // add(index, element) - beech mein ghusao
        names.add(1, "Pradeep");
        System.out.println(names); // [Saurabh, Pradeep, Piyush, Aman]

        // get - index se element lo
        System.out.println("Index 0 par: " + names.get(0));

        // size - kitne element hain
        System.out.println("Size: " + names.size());

        // contains - hai ya nahi check karo
        System.out.println("Aman hai? " + names.contains("Aman"));
        System.out.println("Rahul hai? " + names.contains("Rahul"));

        // remove - hatao
        names.remove("Piyush");
        System.out.println("Remove ke baad: " + names);

        // iterate - for-each loop se ghumo
        for (String name : names) {
            System.out.println(name);
        }
    }
}
