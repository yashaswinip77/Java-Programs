class ParentView {
    void show() {
        System.out.println("class A");
    }
}

class ChildView extends ParentView {
    void show() {
        System.out.println("class B");
    }
}

public class SubclassShowDispatch {
    public static void main(String[] args) {
        ParentView obj = new ChildView();
        obj.show();
    }
}


/*
================ OUTPUT ================
class B
========================================
*/
