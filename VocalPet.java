interface VocalPet {
    void sound();
}

class LoyalDog implements VocalPet {
    @Override
    public void sound() {
        System.out.println("Dog barks");
    }
}

public class InterfaceSoundDemo {
    public static void main(String[] args) {
        VocalPet a = new LoyalDog();
        a.sound();
    }
}
/*
================ OUTPUT ================
Dog barks
========================================
*/
