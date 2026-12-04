public class ExceptionMessageDemo {
    public static void main(String[] args) {
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}


/*
================ OUTPUT ================
/ by zero
========================================
*/
