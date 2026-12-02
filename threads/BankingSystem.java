package threads;

public class BankingSystem {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(1000);

        Runnable depositTask = () -> {
            try {
                account.deposit(200);
                account.deposit(0);
            } catch (IllegalArgumentException exception) {
                System.out.println(Thread.currentThread().getName()
                        + " rejected deposit: " + exception.getMessage());
            }
        };

        Runnable withdrawalTask = () -> {
            try {
                account.withdraw(800);
                account.withdraw(1200);
                account.withdraw(-50);
            } catch (IllegalArgumentException exception) {
                System.out.println(Thread.currentThread().getName()
                        + " rejected withdrawal: " + exception.getMessage());
            }
        };

        Thread deposits = new Thread(depositTask, "Deposit-Thread");
        Thread withdrawals = new Thread(withdrawalTask, "Withdrawal-Thread");

        deposits.start();
        withdrawals.start();

        try {
            deposits.join();
            withdrawals.join();
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            System.out.println("The main thread was interrupted.");
        }

        System.out.println("Final balance: " + account.getBalance());
    }
}
