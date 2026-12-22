package DAY6;

class Vehicle {
    final int regNo = 101;
    int rate = 500;

    void display() {
        System.out.println("Reg No: " + regNo);
        System.out.println("Rate: " + rate);
    }
}

class Car extends Vehicle {
    void calculate() {
        System.out.println("Car Rent: " + (rate * 2));
    }
}

class Bike extends Vehicle {
    void calculate() {
        System.out.println("Bike Rent: " + rate);
    }
}

public class Abstract4 {
    public static void main(String[] args) {

        Car c = new Car();
        Bike b = new Bike();

        c.display();
        c.calculate();

        System.out.println();

        b.display();
        b.calculate();
    }
}
