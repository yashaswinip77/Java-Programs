class PupilRecord {
    private String name;
    private int age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}

public class EncapProfile {
    public static void main(String[] args) {
        PupilRecord s = new PupilRecord();
        s.setName("Rahul");
        s.setAge(20);

        System.out.println(s.getName());
        System.out.println(s.getAge());
    }
}


/*
================ OUTPUT ================
Rahul
20
========================================
*/
