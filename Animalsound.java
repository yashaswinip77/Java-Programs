class AnimalSound {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class BarkingDog extends AnimalSound {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

class MeowingCat extends AnimalSound {
    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}

public class DynamicDispatchDemo {
    public static void main(String[] args) {
        AnimalSound a;

        a = new BarkingDog();
        a.sound();

        a = new MeowingCat();
        a.sound();
    }
}
/*
================ OUTPUT ================
Dog barks
Cat meows
========================================
*/
