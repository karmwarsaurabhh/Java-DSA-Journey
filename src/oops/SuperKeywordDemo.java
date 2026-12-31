package oops;

// super keyword: child class se parent ko access karne ke liye.
// 1) super.variable - parent ka variable (jab naam same ho)
// 2) super.method() - parent ka method
// 3) super(...) - parent ka constructor
class VehicleSuper {
    String type = "Vehicle";

    VehicleSuper() {
        System.out.println("Vehicle constructor called");
    }

    void start() {
        System.out.println("Vehicle is starting");
    }
}

class CarSuper extends VehicleSuper {
    String type = "Car"; // parent ke type se naam takra raha hai

    CarSuper() {
        super(); // parent constructor call - pehli line honi chahiye
        System.out.println("Car constructor called");
    }

    void show() {
        System.out.println("Child type: " + type);       // Car
        System.out.println("Parent type: " + super.type); // Vehicle
    }

    @Override
    void start() {
        super.start(); // pehle parent ka start chalao
        System.out.println("Car is starting with key");
    }
}

public class SuperKeywordDemo {
    public static void main(String[] args) {
        CarSuper car = new CarSuper();
        car.show();
        car.start();
    }
}
