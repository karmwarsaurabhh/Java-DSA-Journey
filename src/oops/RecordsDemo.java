package oops;

// Record: sirf data rakhne wali class ka shortcut (Java 16+).
// Fields final hote hain, constructor/getters/toString/equals
// sab compiler khud bana deta hai. Record inherit nahi hota.
record StudentRecord(String name, int age, double marks) {

    // Custom method bhi likh sakte ho record mein
    String grade() {
        if (marks >= 90) return "A";
        if (marks >= 75) return "B";
        if (marks >= 60) return "C";
        return "D";
    }
}

public class RecordsDemo {
    public static void main(String[] args) {
        StudentRecord s = new StudentRecord("Saurabh", 22, 85.5);

        // Getter ka naam field jaisa hi hota hai: name(), age()
        System.out.println("Name: " + s.name());
        System.out.println("Age: " + s.age());
        System.out.println("Marks: " + s.marks());
        System.out.println("Grade: " + s.grade());
        System.out.println(s); // toString ready-made milta hai

        // s.age = 23; // ERROR: record ke fields final hote hain
    }
}
