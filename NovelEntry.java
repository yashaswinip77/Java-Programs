class NovelEntry {
    String title;
    double price;

    NovelEntry() {
        this("ABC", 300.0);
    }

    NovelEntry(String title, double price) {
        this.title = title;
        this.price = price;
    }

    void showInfo() {
        System.out.println("Title: " + title + ", Price: " + price);
    }
}

public class BookCatalog {
    public static void main(String[] args) {
        NovelEntry b1 = new NovelEntry();
        NovelEntry b2 = new NovelEntry("Java Basics", 450.0);

        b1.showInfo();
        b2.showInfo();
    }
}


/*
================ OUTPUT ================
Title: ABC, Price: 300.0
Title: Java Basics, Price: 450.0
========================================
*/
