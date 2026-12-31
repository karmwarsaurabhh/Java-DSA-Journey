package oops;

// Array of Objects: ek hi type ke bahut saare objects ek array mein.
// Pehle array banta hai (null references), phir har index par object.
class StudentArrayObj {
    String name;
    int marks;

    StudentArrayObj(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println(name + " - " + marks + " marks");
    }
}

public class ArrayOfObjectsDemo {
    public static void main(String[] args) {
        // 3 students ka array
        StudentArrayObj[] students = new StudentArrayObj[3];
        students[0] = new StudentArrayObj("Saurabh", 85);
        students[1] = new StudentArrayObj("Piyush", 78);
        students[2] = new StudentArrayObj("Aman", 92);

        int total = 0;
        for (StudentArrayObj s : students) {
            s.display();
            total += s.marks;
        }
        System.out.println("Average marks: " + (total / (double) students.length));
    }
}
