package DAY6;


class Device {
    final int id = 101;

    void off() {
        System.out.println("OFF");
    }
}

class Light extends Device {
    void on() {
        System.out.println("Light ON");
    }
}

class Fan extends Device {
    void on() {
        System.out.println("Fan ON");
    }
}

class AC extends Device {
    void on() {
        System.out.println("AC ON");
    }
}

public class Abstract7 {
    public static void main(String[] args) {

        Light l = new Light();
        Fan f = new Fan();
        AC a = new AC();

        l.on();
        l.off();

        f.on();
        f.off();

        a.on();
        a.off();
    }
}
