class LivingCreature {
    void sound() {
        System.out.println("Animal makes a sound");
    }

    final void breathe() {
        System.out.println("Animal breathes");
    }
}

class Terrier extends LivingCreature {
    @Override
    void sound() {
        super.sound();
        System.out.println("Dog barks");
    }
}

public class FinalMethodAndSuper {
    public static void main(String[] args) {
        Terrier d = new Terrier();
        d.sound();
        d.breathe();
    }
}


/*
================ OUTPUT ================
Animal makes a sound
Dog barks
Animal breathes
========================================
*/
