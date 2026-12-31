package oops;

// Constructor Overloading: ek hi class ke multiple constructors,
// parameters alag-alag. Object banate time jo arguments doge,
// waisa constructor chalega.
class StudentCtor {
    String name;
    int age;

    // Default constructor - koi parameter nahi
    StudentCtor() {
        this.name = "Unknown";
        this.age = 0;
    }

    // Sirf naam wala constructor
    StudentCtor(String name) {
        this.name = name;
        this.age = 0;
    }

    // Naam + age wala constructor
    StudentCtor(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println(name + " - " + age + " years");
    }
}

public class ConstructorOverloading {
    public static void main(String[] args) {
        StudentCtor s1 = new StudentCtor();
        StudentCtor s2 = new StudentCtor("Saurabh");
        StudentCtor s3 = new StudentCtor("Piyush", 21);
        s1.display();
        s2.display();
        s3.display();
    }
}
