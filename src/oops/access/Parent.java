package oops.access;

// Access Modifiers:
// public    - har jagah se access
// protected - same package + dusre package mein sirf child class (child reference se)
// default   - sirf same package (koi keyword nahi likhte)
// private   - sirf isi class ke andar
public class Parent {
    public String publicVar = "public - sab jagah dikhta hai";
    protected String protectedVar = "protected - package + child class";
    String defaultVar = "default - sirf same package";
    private String privateVar = "private - sirf Parent class ke andar";

    public void showPrivate() {
        // private member ko class ke andar se dikha sakte hain
        System.out.println(privateVar);
    }
}
