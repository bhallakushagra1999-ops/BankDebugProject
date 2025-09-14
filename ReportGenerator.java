public class ReportGenerator {
    private Bank bank;

    public ReportGenerator(Bank bank) {
        this.bank = bank;
    }

    public void printCustomerReports() {
        for (Customer c : bank.getCustomers().values()) {
            System.out.println("Customer: " + c.getName());
            for (Account a : c.getAccounts()) {
                System.out.println("   Account: " + a.getName() + " | Balance: " + a.getBalance());
                System.out.println("   Transactions:");
                for (Transaction t : a.getTransactions()) {
                    System.out.println("      " + t);
                }
            }
        }
    }

    public void printRichestCustomer() {
        Customer richest = null;
        double max = 0;
        for (Customer c : bank.getCustomers().values()) {
            double total = c.getTotalBalance();
            if (total > max) {
                max = total;
                richest = c;
            }
        }
        if (richest != null) {
            System.out.println("Richest Customer: " + richest.getName() + " | Total Balance: " + max);
        }
    }
}
