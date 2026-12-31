package basics;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BufferedReaderInput {
    static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter Your name: ");
        String name = br.readLine();

        System.out.println("Enter Your age : ");
        int age = Integer.parseInt(br.readLine());


        System.out.println("Enter Your marks : ");
        int marks = Integer.parseInt(br.readLine());

        System.out.println("My name is "+ name+ " i am " +age+ " years old and My marks is "+marks +".");




    }
}
