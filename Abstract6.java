package DAY6;


class Payment {
    final int id = 101;
    int amount = 5000;

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Amount: " + amount);
    }
}

class CreditCard extends Payment {
    void pay() {
        System.out.println("Credit Card Payment");
    }
}

class UPI extends Payment {
    void pay() {
        System.out.println("UPI Payment");
    }
}

class NetBanking extends Payment {
    void pay() {
        System.out.println("Net Banking Payment");
    }
}

public class Abstract6 {
    public static void main(String[] args) {

        CreditCard c = new CreditCard();
        UPI u = new UPI();
        NetBanking n = new NetBanking();

        c.display();
        c.pay();

        System.out.println();

        u.display();
        u.pay();

        System.out.println();

        n.display();
        n.pay();
    }
}
