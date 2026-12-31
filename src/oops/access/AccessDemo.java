package oops.access;

// Same package (oops.access) se Parent ko access karna.
// Yahan public, protected aur default teeno chalenge,
// private nahi chalega.
public class AccessDemo {
    public static void main(String[] args) {
        Parent p = new Parent();
        System.out.println(p.publicVar);
        System.out.println(p.protectedVar);
        System.out.println(p.defaultVar);
        // System.out.println(p.privateVar); // ERROR: private hai
        p.showPrivate(); // method ke through private value mil gayi
    }
}
