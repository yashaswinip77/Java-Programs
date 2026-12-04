public class ParityCounter {
    public static void main(String[] args) {
        int[] a = {10, 15, 20, 25, 30};
        int even = 0, odd = 0;

        for (int i = 0; i < a.length; i++) {
            if (a[i] % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }

        System.out.println("Even number = " + even);
        System.out.println("odd number = " + odd);
    }
}



/*
================ OUTPUT ================
Even number = 3
odd number = 2
========================================
*/
