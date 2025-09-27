// HelloWorld.java
import java.util.Scanner;

public class HelloWorld {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Ask user for their name
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        // Print greeting
        System.out.println("Hello, " + name + "! Welcome to Java.");
        
        sc.close();
    }
}

