package oops;

// Upcasting: child object ko parent ke reference mein rakhna.
// Animal a = new Dog();  -> ye upcasting hai.
// Isse runtime polymorphism hota hai: method child ka chalega,
// lekin sirf parent mein declared methods hi call kar sakte ho.
class AnimalUpcast {
    void sound() {
        System.out.println("Animal sound");
    }
}

class DogUpcast extends AnimalUpcast {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }

    void fetch() {
        System.out.println("Dog fetches the ball");
    }
}

public class UpcastingDemo {
    public static void main(String[] args) {
        // Upcasting - Dog object, Animal reference
        AnimalUpcast a = new DogUpcast();
        a.sound(); // Dog ka sound chalega (runtime polymorphism)
        // a.fetch(); // ERROR: Animal reference se fetch() nahi dikhega

        // Downcasting - wapas Dog reference mein lana
        DogUpcast d = (DogUpcast) a;
        d.fetch(); // ab chalega
    }
}
