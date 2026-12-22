package DAY6;

class Bank {
    final int accNo = 101;
    final int minBalance = 1000;
    int balance = 5000;

    void deposit(int amount) {
        balance += amount;
    }

    void display() {
        System.out.println("Account No: " + accNo);
        System.out.println("Balance: " + balance);
    }
}

class Savings extends Bank {
    void withdraw(int amount) {
        if (balance - amount >= minBalance) {
            balance -= amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Minimum Balance Required");
        }
    }
}

class Current extends Bank {
    void withdraw(int amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Insufficient Balance");
        }
    }
}

public class Abstract2 {
    public static void main(String[] args) {

        Savings s = new Savings();
        Current c = new Current();

        s.deposit(1000);
        s.withdraw(2000);
        s.display();

        System.out.println();

        c.deposit(1000);
        c.withdraw(3000);
        c.display();
    }
}
