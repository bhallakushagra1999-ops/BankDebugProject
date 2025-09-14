import java.util.ArrayList;
import java.util.List;

public class TransactionHistory {
    private List<Transaction> history = new ArrayList<>();

    public void addTransaction(Transaction t) {
        history.add(t);
    }

    public void printHistory() {
        for (Transaction t : history) {
            System.out.println(t);
        }
    }
}
