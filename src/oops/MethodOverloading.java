package oops;

// Method Overloading: ek hi class mein same naam ke methods,
// lekin parameters alag (count ya type ya order).
// Compiler compile-time par decide karta hai kaunsa method chalega.
class CalculatorOverload {
    // 2 int wala add
    int add(int a, int b) {
        return a + b;
    }

    // 3 int wala add - parameter count alag hai
    int add(int a, int b, int c) {
        return a + b + c;
    }

    // double wala add - parameter type alag hai
    double add(double a, double b) {
        return a + b;
    }
}

public class MethodOverloading {
    public static void main(String[] args) {
        CalculatorOverload calc = new CalculatorOverload();
        System.out.println(calc.add(5, 7));        // 12
        System.out.println(calc.add(5, 7, 8));     // 20
        System.out.println(calc.add(2.5, 3.5));    // 6.0
    }
}
