public class BankAccount {

    private double balance;

    public BankAccount(double initialBalance) {

        if (initialBalance < 0) {
            System.out.println("Balance cannot be negative");
        }

        this.balance = initialBalance;
    }

    // Helper
    public boolean deposit(double amount) {

        if (amount < 0) {
            return false;
        }

        balance += amount;

        return true;

    }

    public boolean withdraw(double amount) {

        if (amount < 0) {
            return false;
        }

        if (amount > balance) {
            return false;
        }

        balance -= amount;

        return true;
    }

    public double getBalance() {
        return balance;
    }
}
