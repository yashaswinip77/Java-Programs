interface RestfulPet {
    void sound();

    default void sleep() {
        System.out.println("Animal is sleeping");
    }
}

class ActiveDog implements RestfulPet {
    public void sound() {
        System.out.println("Dog barks");
    }
}

public class DefaultInterfaceMethodDemo {
    public static void main(String[] args) {
        ActiveDog d = new ActiveDog();
        d.sound();
        d.sleep();
    }
}
/*
================ OUTPUT ================
Dog barks
Animal is sleeping
========================================
*/
