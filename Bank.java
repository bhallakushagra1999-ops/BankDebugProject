import java.util.HashMap;
import java.util.Map;

public class Bank {
    private Map<String, Customer> customers = new HashMap<>();

    public void addCustomer(Customer customer) {
        customers.put(customer.getName(), customer);
    }

    public void transfer(String from, String to, double amount) {
        Account accFrom = null;
        Account accTo = null;

        for (Customer c : customers.values()) {
            for (Account a : c.getAccounts()) {
                if (a.getName().equals(from)) accFrom = a;
                if (a.getName().equals(to)) accTo = a;
            }
        }

        if (accFrom == null || accTo == null) {
            throw new NullPointerException("Account not found");
        }

        accFrom.withdraw(amount);
        accTo.deposit(amount);
    }

    public Map<String, Customer> getCustomers() {
        return customers;
    }
}
