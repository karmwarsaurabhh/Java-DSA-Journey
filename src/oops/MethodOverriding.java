package oops;

// Method Overriding: child class parent ke method ko apni
// implementation deti hai. Naam, parameters sab same rehte hain.
// Runtime par decide hota hai kaunsa method chalega.
class AnimalOverride {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class DogOverride extends AnimalOverride {
    // Parent ka sound() override kiya
    @Override
    void sound() {
        System.out.println("Dog barks: Bhow Bhow");
    }
}

class CatOverride extends AnimalOverride {
    @Override
    void sound() {
        System.out.println("Cat meows: Meow Meow");
    }
}

public class MethodOverriding {
    public static void main(String[] args) {
        AnimalOverride a = new AnimalOverride();
        a.sound();
        DogOverride d = new DogOverride();
        d.sound();
        CatOverride c = new CatOverride();
        c.sound();
    }
}
