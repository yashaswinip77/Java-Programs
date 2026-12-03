class Transport {
    Transport() {
        System.out.println("Vehicle constructor");
    }
}

class Sedan extends Transport {
    Sedan() {
        super();
        System.out.println("Car constructor");
    }
}

public class ParentConstructorNoArg {
    public static void main(String[] args) {
        Sedan c = new Sedan();
    }
}


/*
================ OUTPUT ================
Vehicle constructor
Car constructor
========================================
*/
