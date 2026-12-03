
public class MethodTypesDemo {

    // Method without parameters
    static void display() {
        System.out.println("Welcome to Java");
    }

    // Method with one parameter
    static void greet(String name) {
        System.out.println("Hello " + name);
    }

    // Method with multiple parameters
    static void add(int a, int b) {
        System.out.println("Sum = " + (a + b));
    }

    public static void main(String[] args) {

        display();

        greet("Rahul");

        add(10, 20);
    }
}


/*
================ OUTPUT ================
Welcome to Java
Hello Rahul
Sum = 30
========================================
*/
