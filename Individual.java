class Individual {
    String name;

    Individual(String name) {
        this.name = name;
    }
}

class AcademyMember extends Individual {
    int rollNo;

    AcademyMember(String name, int rollNo) {
        super(name);
        this.rollNo = rollNo;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
    }
}

public class ParentConstructorParam {
    public static void main(String[] args) {
        AcademyMember s = new AcademyMember("Rahul", 20);
        s.display();
    }
}


/*
================ OUTPUT ================
Name: Rahul
Roll No: 20
========================================
*/
