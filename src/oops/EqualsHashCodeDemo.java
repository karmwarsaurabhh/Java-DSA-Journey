package oops;

import java.util.Objects;

// equals() aur hashCode(): do objects ko value se compare karne ke liye.
// Bina override kiye == aur equals() sirf memory address compare karte hain.
// Rule: equals() override karo toh hashCode() bhi override karo.
class StudentEquals {
    String name;
    int rollNo;

    StudentEquals(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        StudentEquals other = (StudentEquals) o;
        return rollNo == other.rollNo && Objects.equals(name, other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, rollNo);
    }
}

public class EqualsHashCodeDemo {
    public static void main(String[] args) {
        StudentEquals s1 = new StudentEquals("Saurabh", 101);
        StudentEquals s2 = new StudentEquals("Saurabh", 101);
        StudentEquals s3 = new StudentEquals("Piyush", 102);

        System.out.println("s1 == s2 : " + (s1 == s2));           // false, alag objects
        System.out.println("s1.equals(s2) : " + s1.equals(s2));   // true, value same
        System.out.println("s1.equals(s3) : " + s1.equals(s3));   // false
        System.out.println("s1 hashCode: " + s1.hashCode());
        System.out.println("s2 hashCode: " + s2.hashCode());      // s1 ke barabar
    }
}
