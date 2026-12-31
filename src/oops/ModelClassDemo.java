package oops;

// Model Class: data rakhne wali class.
// Data members PRIVATE rakho, bahar se access getters/setters se do.
// Isi ko encapsulation kehte hain.
class StudentModel {
    private String name;
    private int age;
    private double marks;

    public StudentModel(String name, int age, double marks) {
        this.name = name;
        this.age = age;
        this.marks = marks;
    }

    // Getters - value padhne ke liye
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getMarks() {
        return marks;
    }

    // Setters - value badalne ke liye, validation ke saath
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Age galat hai, change nahi kiya");
        }
    }

    public void setMarks(double marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        } else {
            System.out.println("Marks 0-100 ke beech hone chahiye");
        }
    }

    // toString - object print karne par ye dikhega
    @Override
    public String toString() {
        return "Student{name='" + name + "', age=" + age + ", marks=" + marks + "}";
    }
}

public class ModelClassDemo {
    public static void main(String[] args) {
        StudentModel s = new StudentModel("Saurabh", 22, 85.5);
        System.out.println(s); // toString() chalega

        // s.age = 25; // ERROR: age private hai
        s.setAge(23);
        s.setMarks(150); // validation rokega
        System.out.println("Name: " + s.getName());
        System.out.println("Age: " + s.getAge());
        System.out.println("Marks: " + s.getMarks());
    }
}
