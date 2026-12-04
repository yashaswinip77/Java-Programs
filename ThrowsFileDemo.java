import java.io.IOException;

public class ThrowsFileDemo {
    static void tst() throws IOException {
        throw new IOException("File error");
    }

    public static void main(String[] args) {
        try {
            tst();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}


/*
================ OUTPUT ================
File error
========================================
*/
