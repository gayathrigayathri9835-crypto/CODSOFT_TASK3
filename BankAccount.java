public class BankAccount {

    private double balance;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {

        if (amount > 0) {
            balance += amount;
        } else {
            System.out.println("[ERROR] Invalid deposit amount!");
        }
    }

    public boolean withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("[ERROR] Invalid withdrawal amount!");
            return false;
        }

        if (amount > balance) {
            System.out.println("[ERROR] Insufficient balance!");
            return false;
        }

        balance -= amount;

        System.out.println("[SUCCESS] Withdrawal completed!");

        return true;
    }
}