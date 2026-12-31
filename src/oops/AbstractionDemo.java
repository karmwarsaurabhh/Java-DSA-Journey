package oops;

// Abstraction: sirf "kya karna hai" batao, "kaise karna hai" chhupao.
// Abstract class ka object nahi banta.
// Abstract method ki body nahi hoti - child ko likhni padti hai.
abstract class ShapeAbstract {
    String color;

    ShapeAbstract(String color) {
        this.color = color;
    }

    // Abstract method - har shape ka area alag tareeke se niklega
    abstract double area();

    // Normal method bhi ho sakta hai abstract class mein
    void displayColor() {
        System.out.println("Color: " + color);
    }
}

class CircleAbstract extends ShapeAbstract {
    double radius;

    CircleAbstract(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

class RectangleAbstract extends ShapeAbstract {
    double length, width;

    RectangleAbstract(String color, double length, double width) {
        super(color);
        this.length = length;
        this.width = width;
    }

    @Override
    double area() {
        return length * width;
    }
}

public class AbstractionDemo {
    public static void main(String[] args) {
        // ShapeAbstract s = new ShapeAbstract("Red"); // ERROR: abstract class ka object nahi banta
        ShapeAbstract circle = new CircleAbstract("Red", 5);
        circle.displayColor();
        System.out.println("Circle area: " + circle.area());

        ShapeAbstract rect = new RectangleAbstract("Blue", 4, 6);
        rect.displayColor();
        System.out.println("Rectangle area: " + rect.area());
    }
}
