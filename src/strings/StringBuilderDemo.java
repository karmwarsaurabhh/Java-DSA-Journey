package strings;

// Syllabus Class 34: StringBuilder - mutable string
// String immutable hoti hai, StringBuilder ko badal sakte hain
// isliye zyada changes karne hon toh StringBuilder use karo
public class StringBuilderDemo {
    public static void main(String[] args) {
        // Constructor 1: khaali, default capacity 16
        StringBuilder sb1 = new StringBuilder();
        System.out.println("sb1 capacity: " + sb1.capacity()); // 16

        // Constructor 2: apni capacity do
        StringBuilder sb2 = new StringBuilder(50);
        System.out.println("sb2 capacity: " + sb2.capacity()); // 50

        // Constructor 3: string se banao, capacity = length + 16
        StringBuilder sb = new StringBuilder("Hello");
        System.out.println("sb: " + sb + ", capacity: " + sb.capacity()); // 21

        // append - aakhir mein jodo
        sb.append(" World");
        System.out.println("append ke baad: " + sb); // Hello World

        // insert - beech mein ghusao (index 5 par)
        sb.insert(5, " Java");
        System.out.println("insert ke baad: " + sb); // Hello Java World

        // delete - index 5 se 10 tak hatao (10 wala include nahi)
        sb.delete(5, 10);
        System.out.println("delete ke baad: " + sb); // Hello World

        // reverse - ulta kar do
        sb.reverse();
        System.out.println("reverse ke baad: " + sb); // dlroW olleH

        // length aur charAt bhi String jaisi hi hai
        System.out.println("length: " + sb.length());
    }
}
