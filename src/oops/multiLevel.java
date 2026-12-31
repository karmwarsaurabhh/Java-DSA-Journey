package oops;

class GrandParent {
    void property() {
        System.out.println("He has 100 acres of property.");
    }
}

class parent extends GrandParent {
    void car() {
        System.out.println("He has GLS.");
    }
}

class child extends parent {
    void money() {
        System.out.println("He has 100cr networth.");
    }
}

public class multiLevel {
    public static void main(String[] args) {
        child obj = new child();
        obj.property();
        obj.car();
        obj.money();
    }
}
