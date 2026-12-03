class BindingSample {
    void show() {
        System.out.println("Static Binding");
    }
}

public class StaticBindingDemo {
    public static void main(String[] args) {
        BindingSample obj = new BindingSample();
        obj.show();
    }
}
/*
================ OUTPUT ================
Static Binding
========================================
*/
