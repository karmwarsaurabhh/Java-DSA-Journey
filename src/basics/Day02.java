package basics;

public class Day02 {
    static void main(String[] args) {
        int a = 15;
        int b = 20;

        int c = a;
        a = b;
        b = c;

        System.out.println(a);
        System.out.println(b);
    }
}
