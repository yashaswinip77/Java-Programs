class WildAnimal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class DomesticDog extends WildAnimal {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

public class SoundOverrideDemo {
    public static void main(String[] args) {
        DomesticDog d = new DomesticDog();
        d.sound();
    }
}


/*
================ OUTPUT ================
Dog barks
========================================
*/
