class StaffPay {
    void calculateSalary() {
        System.out.println("Calculating employee salary");
    }
}

class SoftwareEngineer extends StaffPay {
    @Override
    void calculateSalary() {
        System.out.println("Calculating developer salary");
    }
}

class ProjectLead extends StaffPay {
    @Override
    void calculateSalary() {
        System.out.println("Calculating manager salary");
    }
}

public class PayrollOverrideDemo {
    public static void main(String[] args) {
        SoftwareEngineer d = new SoftwareEngineer();
        ProjectLead m = new ProjectLead();

        d.calculateSalary();
        m.calculateSalary();
    }
}


/*
================ OUTPUT ================
Calculating developer salary
Calculating manager salary
========================================
*/
