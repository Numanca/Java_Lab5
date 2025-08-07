package lab5;


public class ThreadWithdrawal extends Thread {
    Bank bank;
    String name;
    int amount;

    public ThreadWithdrawal(Bank bank, String name, int amount) {
        this.bank = bank;
        this.name = name;
        this.amount = amount;
    }

    public void run() {
        bank.withdraw(name, amount);
    }
}
