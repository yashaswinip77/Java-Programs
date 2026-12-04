interface Greeting {
    default void sayHello() {
        printMessage("Hello!");
    }

    private void printMessage(String message) {
        System.out.println(message);
    }
}

class SchoolLearner implements Greeting {
    public static void main(String[] args) {
        SchoolLearner s = new SchoolLearner();
        s.sayHello();
        // s.printMessage("Hi"); // Error: printMessage(String) has private access in Greeting
    }
}


/*
================ OUTPUT ================
Hello!
========================================
*/
