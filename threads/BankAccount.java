package threads;

public class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.balance = initialBalance;
    }

    public synchronized void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero.");
        }

        balance += amount;
        System.out.println(Thread.currentThread().getName()
                + " deposited " + amount
                + " | Balance: " + balance);
    }

    public synchronized boolean withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }

        if (amount > balance) {
            System.out.println(Thread.currentThread().getName()
                    + " could not withdraw " + amount
                    + " | Insufficient balance: " + balance);
            return false;
        }

        balance -= amount;
        System.out.println(Thread.currentThread().getName()
                + " withdrew " + amount
                + " | Balance: " + balance);
        return true;
    }

    public synchronized double getBalance() {
        return balance;
    }
}
