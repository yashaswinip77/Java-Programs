
class Student {
    String name;
    int age;

    // Default constructor
    Student() {
        name = "Unknown";
        age = 0;
    }

    // Constructor with one parameter
    Student(String n) {
        name = n;
        age = 0;
    }

    // Constructor with two parameters
    Student(String n, int a) {
        name = n;
        age = a;
    }
}

public class ConstructorOverloadingDemo {
    public static void main(String[] args) {

        Student s1 = new Student();

        Student s2 = new Student("Rahul");

        Student s3 = new Student("Priya", 21);

        System.out.println(s1.name + " " + s1.age);
        System.out.println(s2.name + " " + s2.age);
        System.out.println(s3.name + " " + s3.age);
    }
}


/*
================ OUTPUT ================
Unknown 0
Rahul 0
Priya 21
========================================
*/
