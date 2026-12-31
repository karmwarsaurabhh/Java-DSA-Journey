package oops;

// final keyword ke 3 use:
// 1) final variable - value change nahi ho sakti (constant)
// 2) final method - override nahi ho sakta
// 3) final class - inherit (extend) nahi ho sakti
class ParentFinal {
    final double PI = 3.14159; // constant

    final void show() {
        System.out.println("Ye final method hai, override nahi hoga");
    }
}

class ChildFinal extends ParentFinal {
    // void show() { } // ERROR: final method override nahi kar sakte
}

// final class - isko koi extend nahi kar sakta
final class UtilityFinal {
    void hello() {
        System.out.println("Hello from final class");
    }
}
// class MyUtil extends UtilityFinal { } // ERROR

public class FinalKeywordDemo {
    public static void main(String[] args) {
        ChildFinal obj = new ChildFinal();
        System.out.println("PI = " + obj.PI);
        // obj.PI = 3.14; // ERROR: final variable change nahi hota
        obj.show();

        UtilityFinal u = new UtilityFinal();
        u.hello();
    }
}
