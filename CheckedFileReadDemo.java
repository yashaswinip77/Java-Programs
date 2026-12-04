import java.io.FileNotFoundException;
import java.io.FileReader;

public class CheckedFileReadDemo {
    public static void main(String[] args) {
        try {
            FileReader file = new FileReader("data.txt");
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        }
    }
}

/*
================ OUTPUT ================
File not found
========================================
*/
