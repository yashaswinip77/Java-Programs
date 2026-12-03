class Learner {
    String name;
    int age;

    Learner() {
        this("unknown", 0);
    }

    Learner(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

public class LearnerChain {
    public static void main(String[] args) {
        Learner l1 = new Learner();
        Learner l2 = new Learner("Asha", 19);

        l1.display();
        l2.display();
    }
}



/*
================ OUTPUT ================
Name: unknown, Age: 0
Name: Asha, Age: 19
========================================
*/
