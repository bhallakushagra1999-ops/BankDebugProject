import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Account acc1 = new Account("JohnAcc1", 1000);
        Account acc2 = new Account("JohnAcc2", 200);
        Account acc3 = new Account("AliceAcc", 500);

        Customer john = new Customer("John");
        john.addAccount(acc1);
        john.addAccount(acc2);

        Customer alice = new Customer("Alice");
        alice.addAccount(acc3);

        List<Customer> customers = new ArrayList<>();
        customers.add(john);
        customers.add(alice);

        Bank bank = new Bank();
        bank.addAccount(acc1);
        bank.addAccount(acc2);
        bank.addAccount(acc3);

        try {
            acc1.deposit(200);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            acc2.withdraw(500);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        //acc2.withdraw(500);
        bank.transfer("JohnAcc1", "AliceAcc", 300);

        BankUtils.printAllAccounts(customers);

        Customer richest = BankUtils.richestCustomer(customers);
        System.out.println("Richest Customer: " + (richest != null ? richest.getName() : "None"));
    }
}
