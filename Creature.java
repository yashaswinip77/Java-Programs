class Creature {
    void eat() {
        System.out.println("Animal eats");
    }
}

class Canine extends Creature {
    void bark() {
        System.out.println("Dog Barks");
    }
}

public class PetInheritance {
    public static void main(String[] args) {
        Canine d = new Canine();
        d.eat();
        d.bark();
    }
}


/*
================ OUTPUT ================
Animal eats
Dog Barks
========================================
*/
