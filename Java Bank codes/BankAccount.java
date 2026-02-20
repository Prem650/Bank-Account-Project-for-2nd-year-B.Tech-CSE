public class BankAccount {
    private int accountNumber;
    private String accountHolder;
    private double balance;

    public BankAccount(int accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) throws BankException {
        if (amount <= 0) {
            throw new BankException("Invalid deposit amount");
        }
        balance += amount;
    }

    public void withdraw(double amount) throws BankException {
        if (amount > balance) {
            throw new BankException("Insufficient balance");
        }
        balance -= amount;
    }

    @Override
    public String toString() {
        return accountNumber + " | " + accountHolder + " | Balance: ₹" + balance;
    }
}