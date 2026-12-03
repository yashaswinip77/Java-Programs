class Beast {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Hound extends Beast {
    void sound() {
        System.out.println("Dog barks");
    }

    void display() {
        sound();
        super.sound();
    }
}

public class ParentMethodCall {
    public static void main(String[] args) {
        Hound d = new Hound();
        d.display();
    }
}


/*
================ OUTPUT ================
Dog barks
Animal makes a sound
========================================
*/
