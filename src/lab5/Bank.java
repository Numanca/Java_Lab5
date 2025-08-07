package lab5;



public class Bank {
    static int balance = 500; // Starting with $500

    // Withdraw method (synchronized)
    static synchronized void withdraw(String name, int amount) {
        if (balance >= amount) {
            System.out.println(name + " withdrew $" + amount);
            balance -= amount;
            System.out.println("Balance after withdrawal: $" + balance);
        } else {
            System.out.println(name + " attempted to withdraw $" + amount);
            System.out.println("Insufficient funds. Balance: $" + balance);
        }

        try {
            Thread.sleep(1000); // Simulate delay
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // Deposit method (synchronized)
    static synchronized void deposit(String name, int amount) {
        System.out.println(name + " deposited $" + amount);
        balance += amount;
        System.out.println("Balance after deposit: $" + balance);

        try {
            Thread.sleep(1000); // Simulate delay
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
