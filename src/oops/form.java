package oops;
public class form {

    String name ;//instance variable | initialized by own
    int age;
    String email;
    long phoneNo;

    public static void main(String[] args) {
        form user1 = new form();
        System.out.println(user1.name);
        System.out.println(user1.age);
        System.out.println(user1.phoneNo);
        System.out.println(user1.email);
    }


}
