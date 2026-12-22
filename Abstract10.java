package DAY6;

class Robot {
    final int id = 101;

    void init() {
        System.out.println("Robot Initialized");
    }
}

class Navigation extends Robot {
    void run() {
        System.out.println("Navigation Started");
    }
}

class Detection extends Robot {
    void run() {
        System.out.println("Object Detection Started");
    }
}

class Avoidance extends Robot {
    void run() {
        System.out.println("Obstacle Avoidance Started");
    }
}

public class Abstract10 {
    public static void main(String[] args) {

        Navigation n = new Navigation();
        Detection d = new Detection();
        Avoidance a = new Avoidance();

        n.init();
        n.run();

        d.init();
        d.run();

        a.init();
        a.run();
    }
}
