import java.time.LocalDateTime;

public class Transaction {
    private String type;      // "DEPOSIT", "WITHDRAW", "TRANSFER"
    private double amount;
    private LocalDateTime timestamp;
    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }


    public Transaction(String type, double amount) {
        this.type = type;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
    }

    public String toString() {
        return timestamp + " | " + type + " | " + amount;
    }
}
