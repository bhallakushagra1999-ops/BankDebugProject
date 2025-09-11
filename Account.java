import java.util.ArrayList;
import java.util.List;

public class Account {
    private String name;
    private double balance;
    private List<String> transactions;

    public Account(String name, double balance) {
        this.name = name;
        this.balance = balance;
        this.transactions = new ArrayList<>();
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        balance += amount;
        transactions.add("Deposited: " + amount);
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            throw new RuntimeException("Insufficient funds");
        }
        balance -= amount;
        transactions.add("Withdrew: " + amount);
    }

    public String getName() { return name; }
    public double getBalance() { return balance; }
    public void showTransactions() {
        for (String t : transactions) System.out.println(t);
    }
}
