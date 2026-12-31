package oops.other;

import oops.access.Parent;

// Dusre package se access:
// public - chalega
// protected - sirf child class mein, child ke reference se chalega
// default - nahi chalega (dusra package hai)
// private - nahi chalega
public class ChildAccessDemo extends Parent {
    public static void main(String[] args) {
        ChildAccessDemo child = new ChildAccessDemo();
        System.out.println(child.publicVar);
        System.out.println(child.protectedVar); // child reference se protected mil gaya
        // System.out.println(child.defaultVar); // ERROR: default dusre package mein nahi
        // System.out.println(child.privateVar); // ERROR: private hai

        Parent p = new Parent();
        System.out.println(p.publicVar);
        // System.out.println(p.protectedVar); // ERROR: parent reference se protected nahi milega
    }
}
