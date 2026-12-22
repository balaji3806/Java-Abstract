package DAY6;

class Employee {
    final int code = 101;
    int days = 25;

    void display() {
        System.out.println("Days: " + days);
        System.out.println("Code: " + code);
    }
}

class Permanent extends Employee {
    void salary() {
        System.out.println("Deduction: 2500");
    }
}

class Contract extends Employee {
    void salary() {
        System.out.println("Deduction: 1500");
    }
}

public class Abstract8 {
    public static void main(String[] args) {

        Permanent p = new Permanent();
        Contract c = new Contract();

        p.display();
        p.salary();

        System.out.println();

        c.display();
        c.salary();
    }
}
