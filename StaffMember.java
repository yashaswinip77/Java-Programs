class StaffMember {
    String name;

    StaffMember(String name) {
        this.name = name;
    }

    void displayPerson() {
        System.out.println("Name: " + name);
    }
}

class OfficeWorker extends StaffMember {
    int employeeId;

    OfficeWorker(String name, int employeeId) {
        super(name);
        this.employeeId = employeeId;
    }

    void displayEmployee() {
        System.out.println("Employee ID: " + employeeId);
    }
}

class TeamLead extends OfficeWorker {
    String department;

    TeamLead(String name, int employeeId, String department) {
        super(name, employeeId);
        this.department = department;
    }

    void displayManager() {
        System.out.println("Department: " + department);
    }
}

public class MultilevelHierarchy {
    public static void main(String[] args) {
        TeamLead m = new TeamLead("Priya", 101, "IT");
        m.displayPerson();
        m.displayEmployee();
        m.displayManager();
    }
}


/*
================ OUTPUT ================
Name: Priya
Employee ID: 101
Department: IT
========================================
*/
