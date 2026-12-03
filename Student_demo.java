
class Student {
    String name;
    int age;

    void study() {
        System.out.println(name + " is studying");
    }

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class StudentObjectDemo {
    public static void main(String[] args) {

        Student s1 = new Student();
        s1.name = "Rahul";
        s1.age = 20;

        s1.displayDetails();
        s1.study();

        Student s2 = new Student();
        s2.name = "Priya";
        s2.age = 21;

        s2.displayDetails();
        s2.study();
    }
}


/*
================ OUTPUT ================
Name: Rahul
Age: 20
Rahul is studying
Name: Priya
Age: 21
Priya is studying
========================================
*/
