import java.util.HashMap;
import java.util.Map;

public class Bank {
    private Map<String, Account> accounts = new HashMap<>();

    public void addAccount(Account account) {
        accounts.put(account.getName(), account);
    }

    public void transfer(String from, String to, double amount) {
        if (amount<=0){
            throw new IllegalArgumentException("Transfer amount should be positive");
        }
        Account a1 = accounts.get(from);
        Account a2 = accounts.get(to);

        if (a1 == null || a2 == null) {
            throw new NullPointerException("Account not found");
        }


        a1.withdraw(amount);
        a2.deposit(amount);
    }
}
