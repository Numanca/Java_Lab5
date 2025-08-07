package lab5;


public class ThreadDeposit extends Thread {
    Bank bank;
    String name;
    int amount;

    public ThreadDeposit(Bank bank, String name, int amount) {
        this.bank = bank;
        this.name = name;
        this.amount = amount;
    }

    public void run() {
        bank.deposit(name, amount);
    }
}
