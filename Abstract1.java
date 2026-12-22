package DAY6;

class Employee {
    final int id = 101;
    String name = "Balaji";

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }

    void salary() {
        System.out.println("Employee Salary");
    }
}

class TeachingStaff extends Employee {
    void salary() {
        System.out.println("Teaching Staff Salary: 30000");
    }
}

class AdministrativeStaff extends Employee {
    void salary() {
        System.out.println("Administrative Staff Salary: 20000");
    }
}

public class Abstract1 {
    public static void main(String[] args) {

        TeachingStaff t = new TeachingStaff();
        AdministrativeStaff a = new AdministrativeStaff();

        System.out.println("Teaching Staff");
        t.display();
        t.salary();

        System.out.println();

        System.out.println("Administrative Staff");
        a.display();
        a.salary();
    }
}
