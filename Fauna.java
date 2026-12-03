class Fauna {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Puppy extends Fauna {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

class Kitty extends Fauna {
    @Override
    void sound() {
        System.out.println("Cat Meow");
    }
}

public class AnimalChorusOverride {
    public static void main(String[] args) {
        Puppy d = new Puppy();
        Kitty c = new Kitty();

        d.sound();
        c.sound();
    }
}
/*
================ OUTPUT ================
Dog barks
Cat Meow
========================================
*/
