public class Account {
    private String name;
    private double balance;
    private TransactionHistory history;

    public Account(String name, double balance) {
        this.name = name;
        this.balance = balance;
        this.history = new TransactionHistory();
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        balance += amount;
        history.add(new Transaction("DEPOSIT", amount));
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            throw new RuntimeException("Insufficient funds");
        }
        balance -= amount;
        history.add(new Transaction("WITHDRAW", amount));
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public void showTransactions() {
        history.showAll();
    }

    public TransactionHistory getHistory() {
        return history;
    }
}
