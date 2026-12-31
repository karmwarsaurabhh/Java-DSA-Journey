package methods;

// Methods: static vs instance, parameters, return type
// - static method: class ke naam se call hota hai, object nahi chahiye
// - instance (non-static) method: object bana kar call hota hai
public class MethodsDemo {

    // static method, do parameters leta hai, int return karta hai
    static int add(int a, int b) {
        return a + b;
    }

    // instance method, String return karta hai
    String greet(String name) {
        return "Hello " + name;
    }

    // void method: kuch return nahi karta, sirf print karta hai
    static void printSquare(int n) {
        System.out.println("Square of " + n + " is " + (n * n));
    }

    public static void main(String[] args) {
        // static method seedha call ho gaya
        int sum = add(5, 7);
        System.out.println("Sum of 5 & 7 is " + sum);

        printSquare(6);

        // instance method ke liye object banana pada
        MethodsDemo obj = new MethodsDemo();
        System.out.println(obj.greet("Saurabh"));
    }
}
