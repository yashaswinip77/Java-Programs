class HumanBeing {
    String name = "Parent";
}

class Scholar extends HumanBeing {
    String name = "child";

    void display() {
        System.out.println(name);
        System.out.println(super.name);
    }
}

public class ParentFieldAccess {
    public static void main(String[] args) {
        Scholar s = new Scholar();
        System.out.println(s.name);
        s.display();
    }
}

/*
================ OUTPUT ================
child
child
Parent
========================================
*/
