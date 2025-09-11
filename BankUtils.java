import java.util.List;

public class BankUtils {

    public static void printAllAccounts(List<Customer> customers) {
        for (Customer c : customers) {
            System.out.println("Customer: " + c.getName());
            for (Account a : c.getAccounts()) {
                System.out.println("   Account: " + a.getName() + " | Balance: " + a.getBalance());
            }
        }
    }

    public static Customer richestCustomer(List<Customer> customers) {
        Customer richest = null;
        double maxBalance = Double.NEGATIVE_INFINITY;
        for (Customer c : customers) {
            double total = c.getTotalBalance();
            if (total > maxBalance) {
                richest = c;
            }
        }
        return richest;
    }
}
