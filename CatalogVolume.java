class CatalogVolume {
    String title;
    String author;
    double price;
    static int bookCount = 0;

    CatalogVolume(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
        bookCount++;
    }

    void displayBook() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price Rs" + price);
        System.out.println();
    }

    static void displayBookCount() {
        System.out.println("Total books created: " + bookCount);
    }
}

public class BookCounterStatic {
    public static void main(String[] args) {
        CatalogVolume b1 = new CatalogVolume("JP", "James Gosling", 450.0);
        CatalogVolume b2 = new CatalogVolume("Python Basics", "Guido van Rossum", 350.0);
        CatalogVolume b3 = new CatalogVolume("Data Structure", "Mark Allen Weiss", 500.0);

        b1.displayBook();
        b2.displayBook();
        b3.displayBook();

        CatalogVolume.displayBookCount();
    }
}


/*
================ OUTPUT ================
Title: JP
Author: James Gosling
Price Rs450.0

Title: Python Basics
Author: Guido van Rossum
Price Rs350.0

Title: Data Structure
Author: Mark Allen Weiss
Price Rs500.0

Total books created: 3

========================================
*/
