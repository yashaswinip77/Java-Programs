interface CalcHelper {
    static int square(int n) {
        return n * n;
    }
}

public class StaticInterfaceHelper {
    public static void main(String[] args) {
        System.out.println(CalcHelper.square(5));
    }
}
/*
================ OUTPUT ================
25
========================================
*/
