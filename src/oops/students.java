package oops;
import java.util.*;

public class students {
    String name;
    int age;
    static String collegeName = "LNCT";

    static {
        System.out.println("Static method 1");
    }

    {
        System.out.println("Initializer Block 1");
    }
    {
        System.out.println("Initializer Block 2");
    }

    public students(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("constructor called");
    }

    @Override
    public String toString() {
        return "students{" +
                "name='" + name + '\'' +
                ", age=" + age + '\'' +
                ", college name= " + collegeName +
                '}';
    }

    public static void main(String[] args) {

        students s1 = new students("Saurabh", 22);
        students s2 = new students("Piyush", 21);
        students s3 = new students("Aman", 22);
        students s4 = new students("Pradeep", 23);

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);

    }
}

