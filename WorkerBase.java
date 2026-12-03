class WorkerBase {
    void work() {
        System.out.println("Employee is working");
    }
}

class CoderRole extends WorkerBase {
    @Override
    void work() {
        System.out.println("Developer writes code");
    }
}

class QaRole extends WorkerBase {
    @Override
    void work() {
        System.out.println("Tester tests software");
    }
}

public class RuntimePolymorphismWork {
    public static void main(String[] args) {
        WorkerBase e1 = new CoderRole();
        WorkerBase e2 = new QaRole();

        e1.work();
        e2.work();
    }
}
/*
================ OUTPUT ================
Developer writes code
Tester tests software
========================================
*/
