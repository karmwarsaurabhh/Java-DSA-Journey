package methods;

// Varargs: variable length arguments, teen dots (...) se banta hai
// Method ko kitne bhi arguments de sakte ho, andar woh array ban jata hai
// Rule: ek method mein sirf ek varargs, aur woh hamesha last parameter hoga
public class VarargsDemo {

    // kitne bhi numbers ka sum
    static int sum(int... nums) {
        int total = 0;
        for (int n : nums) {
            total += n;
        }
        return total;
    }

    // normal parameter + varargs (varargs last mein hai)
    static void printNames(String title, String... names) {
        System.out.println(title + ":");
        for (String name : names) {
            System.out.println(" - " + name);
        }
    }

    public static void main(String[] args) {
        System.out.println("sum() = " + sum());
        System.out.println("sum(5) = " + sum(5));
        System.out.println("sum(1,2,3) = " + sum(1, 2, 3));
        System.out.println("sum(10,20,30,40) = " + sum(10, 20, 30, 40));

        printNames("Friends", "Piyush", "Aman", "Pradeep");
    }
}
