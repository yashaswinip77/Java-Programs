abstract class LivingBeing {
    abstract void sound();

    void sleep() {
        System.out.println("Animal is sleeping");
    }
}

class GuardDog extends LivingBeing {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

public class AbstractCreatureDemo {
    public static void main(String[] args) {
        LivingBeing a = new GuardDog();
        a.sound();
        a.sleep();
    }
}

/*
================ OUTPUT ================
Dog barks
Animal is sleeping
========================================
*/
