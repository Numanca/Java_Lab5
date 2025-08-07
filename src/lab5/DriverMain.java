package lab5;


public class DriverMain {
    public static void main(String[] args) {
        Bank obj = new Bank();

        // Create 4 withdrawal threads of $100
        ThreadWithdrawal[] withdrawals = new ThreadWithdrawal[4];
        for (int i = 0; i < 4; i++) {
            withdrawals[i] = new ThreadWithdrawal(obj, "Dummy_W-" + (i + 1), 100);
        }

        // Create 4 deposit threads of $50
        ThreadDeposit[] deposits = new ThreadDeposit[4];
        for (int i = 0; i < 4; i++) {
            deposits[i] = new ThreadDeposit(obj, "Dummy_D-" + (i + 1), 50);
        }

        // Start withdrawal threads
        for (ThreadWithdrawal t : withdrawals) {
            t.start();
        }

        // Start deposit threads
        for (ThreadDeposit t : deposits) {
            t.start();
        }
    }
}
