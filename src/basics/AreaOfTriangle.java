package basics;

import java.util.Scanner;

// Heron's formula se triangle ka area
// s = (a+b+c)/2, area = sqrt(s*(s-a)*(s-b)*(s-c))
public class AreaOfTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter side a: ");
        double a = sc.nextDouble();
        System.out.print("Enter side b: ");
        double b = sc.nextDouble();
        System.out.print("Enter side c: ");
        double c = sc.nextDouble();

        // Pehle check karo triangle ban bhi sakta hai ya nahi
        if (a + b <= c || b + c <= a || c + a <= b) {
            System.out.println("Invalid Triangle");
            return;
        }

        double s = (a + b + c) / 2; // semi-perimeter
        double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));
        System.out.println("Area: " + area + " sq units");
    }
}
