import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class BankAccount implements Serializable {
    private static final long serialVersionUID = 2L;

    private String accountNumber;
    private String accountHolderName;
    private double balance;
    private int pin;
    private boolean active; // can be used for Close/Open
    private List<Transaction> transactions;

    public BankAccount(String accountNumber, String accountHolderName, double initialBalance, int pin) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialBalance;
        this.pin = pin;
        this.active = true;
        this.transactions = new ArrayList<>();
        if (initialBalance > 0) {
            transactions.add(new Transaction("DEPOSIT", initialBalance));
        }
    }

    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolderName() { return accountHolderName; }
    public boolean isActive() { return active; }

    public boolean verifyPin(int enteredPin) {
        return this.pin == enteredPin;
    }

    public boolean changePin(int oldPin, int newPin) {
        if (this.pin == oldPin) {
            this.pin = newPin;
            return true;
        }
        return false;
    }

    public boolean deposit(double amount) {
        if (!active) return false;
        if (amount <= 0) return false;
        balance += amount;
        transactions.add(new Transaction("DEPOSIT", amount));
        return true;
    }

    public boolean withdraw(double amount) {
        if (!active) return false;
        if (amount <= 0 || amount > balance) return false;
        balance -= amount;
        transactions.add(new Transaction("WITHDRAW", amount));
        return true;
    }

    public double getBalance() { return balance; }

    public List<Transaction> getTransactions() {
        return new ArrayList<>(transactions); // return copy
    }

    public void showDetails() {
        System.out.println("---------------");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Balance: ₹" + balance);
        System.out.println("Status: " + (active ? "ACTIVE" : "CLOSED"));
        System.out.println("---------------");
    }

    public void closeAccount() {
        this.active = false;
    }
}
