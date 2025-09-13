import java.util.ArrayList;
import java.util.List;

public class TransactionHistory {
    private List<Transaction> transactions = new ArrayList<>();

    public void add(Transaction t) {
        transactions.add(t);
    }

    public void showAll() {
        for (Transaction t : transactions) {
            System.out.println(t);
        }
    }

    public double getTotalDeposited() {
        double total = 0;
        for (Transaction t : transactions) {
            if (t.getType().equals("DEPOSIT")) {
                total += t.getAmount();
            }
        }
        return total;
    }

}
