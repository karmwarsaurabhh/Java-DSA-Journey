package oops;

// Constructor Chaining: ek constructor dusre constructor ko call karta hai.
// this(...) - isi class ka dusra constructor
// super(...) - parent class ka constructor
// Dono hi constructor ki PEHLI line mein hone chahiye.
class PersonChain {
    String name;
    int age;

    PersonChain() {
        this("Unknown", 0); // isi class ka dusra constructor
        System.out.println("Default constructor");
    }

    PersonChain(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Parameterized constructor: " + name);
    }
}

class EmployeeChain extends PersonChain {
    String company;

    EmployeeChain(String name, int age, String company) {
        super(name, age); // parent ka constructor pehle chalega
        this.company = company;
        System.out.println("Employee constructor: " + company);
    }
}

public class ConstructorChaining {
    public static void main(String[] args) {
        System.out.println("--- Sirf default ---");
        PersonChain p = new PersonChain();
        System.out.println(p.name + ", " + p.age);

        System.out.println("--- Employee ---");
        EmployeeChain e = new EmployeeChain("Saurabh", 22, "Sheryians");
        System.out.println(e.name + ", " + e.age + ", " + e.company);
    }
}
