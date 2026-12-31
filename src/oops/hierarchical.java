package oops;

class hParent {
    void property() {
        System.out.println("He has 100 acres of property.");
    }

    void house() {
        System.out.println("He has a sea-facing villa.");
    }

}
class Child1 extends hParent {
    void car() {
        System.out.println("He has GLS.");
    }
}

class Child2 extends hParent {
    void money() {
        System.out.println("He has 100cr networth.");
    }
}

public class hierarchical {
    public static void main(String[] args) {
        Child1 obj1 = new Child1();
        obj1.property();
        obj1.house();
        obj1.car();


        Child2 obj2 = new Child2();
        obj2.property();
        obj2.house();
        obj2.money();
    }
}
