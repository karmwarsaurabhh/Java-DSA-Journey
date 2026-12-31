package oops;

// HAS-A Relationship (Composition): ek class ke paas dusri class ka object.
// Car HAS-A Engine. Inheritance IS-A hota hai (Dog IS-A Animal),
// lekin yahan Car engine nahi hai, Car ke PAAS engine hai.
class EngineHasA {
    int horsePower;

    EngineHasA(int horsePower) {
        this.horsePower = horsePower;
    }

    void start() {
        System.out.println("Engine started with " + horsePower + " HP");
    }
}

class CarHasA {
    String model;
    EngineHasA engine; // Car ke paas ek Engine hai

    CarHasA(String model, int horsePower) {
        this.model = model;
        this.engine = new EngineHasA(horsePower);
    }

    void drive() {
        engine.start();
        System.out.println(model + " is driving");
    }
}

public class HasARelationship {
    public static void main(String[] args) {
        CarHasA car = new CarHasA("Swift", 90);
        car.drive();
    }
}
