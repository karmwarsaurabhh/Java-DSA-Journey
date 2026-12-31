package collections;

// Syllabus Class 35: Generics - type safety ke liye
// <T> matlab type baad mein decide hoga, galat type daalne par compile error aayega

// Generic class: ek hi class Integer, String, kisi bhi type ke liye kaam karegi
class Box<T> {
    private T value;

    public void set(T value) {
        this.value = value;
    }

    public T get() {
        return value;
    }
}

public class GenericsDemo {

    // Generic method: kisi bhi type ka array print kar sakta hai
    public static <T> void printArray(T[] arr) {
        for (T element : arr) {
            System.out.print(element + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Integer wala box
        Box<Integer> intBox = new Box<>();
        intBox.set(100);
        System.out.println("Integer box: " + intBox.get());

        // String wala box - wahi class, alag type
        Box<String> strBox = new Box<>();
        strBox.set("Sheryians");
        System.out.println("String box: " + strBox.get());

        // intBox.set("galat"); // ye line compile hi nahi hogi - yahi type safety hai

        // Generic method dono type par chalega
        Integer[] numbers = {1, 2, 3, 4, 5};
        String[] names = {"Saurabh", "Piyush", "Aman"};
        printArray(numbers);
        printArray(names);
    }
}
