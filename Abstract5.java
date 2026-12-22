package DAY6;


class Patient {
    final int id = 101;
    String name = "Balaji";

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }
}

class Inpatient extends Patient {
    void charge() {
        System.out.println("Charge: 5000");
    }
}

class Outpatient extends Patient {
    void charge() {
        System.out.println("Charge: 1000");
    }
}

public class Abstract5 {
    public static void main(String[] args) {

        Inpatient i = new Inpatient();
        Outpatient o = new Outpatient();

        i.display();
        i.charge();

        System.out.println();

        o.display();
        o.charge();
    }
}
