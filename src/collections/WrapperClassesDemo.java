package collections;

// Syllabus Class 36: Wrapper Classes
// Har primitive type ki ek class hai: int -> Integer, double -> Double, char -> Character
// Collections (ArrayList, HashMap) mein primitive nahi, wrapper lagta hai
public class WrapperClassesDemo {
    public static void main(String[] args) {
        // Auto-boxing: primitive apne aap wrapper ban gaya
        int a = 10;
        Integer obj = a;
        System.out.println("Auto-boxing: " + obj);

        // Unboxing: wrapper wapas primitive ban gaya
        int b = obj;
        System.out.println("Unboxing: " + b);

        // Parsing: String ko number mein badalna (BufferedReader ke saath bahut use hota hai)
        String ageStr = "22";
        int age = Integer.parseInt(ageStr);
        System.out.println("Parsed age + 1 = " + (age + 1));

        double price = Double.parseDouble("99.5");
        System.out.println("Parsed price: " + price);

        // Useful methods aur constants
        System.out.println("Integer.MAX_VALUE: " + Integer.MAX_VALUE);
        System.out.println("Integer.MIN_VALUE: " + Integer.MIN_VALUE);
        System.out.println("Binary of 10: " + Integer.toBinaryString(10));
        System.out.println("Character.isDigit('5'): " + Character.isDigit('5'));
        System.out.println("Character.toUpperCase('a'): " + Character.toUpperCase('a'));
    }
}
