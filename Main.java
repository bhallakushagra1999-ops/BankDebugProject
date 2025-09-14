public class Main {
    public static void main(String[] args) {
        // Accounts
        Account acc1 = new Account("KushAcc1", 1000);
        Account acc2 = new Account("KushAcc2", 150);
        SavingsAccount acc3 = new SavingsAccount("RibhavAcc", 500, 0.05); // ❌ Bug: negative interest

        // Customers
        Customer john = new Customer("Kush");
        john.addAccount(acc1);
        john.addAccount(acc2);

        Customer alice = new Customer("Ribhav");
        alice.addAccount(acc3);

        // Bank
        Bank bank = new Bank();
        bank.addCustomer(john);
        bank.addCustomer(alice);

        // Deposit & Withdraw
        acc1.deposit(200);
        try {
            acc2.withdraw(500); // ❌ Bug: Insufficient funds
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Transfer
        try {
            bank.transfer("KushAcc1", "RibhavAcc", 300);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        acc3.applyInterest();

        // Loan example
        Loan loan = new Loan("Ribhav", 1000, 0.1);
        loan.repay(1200); // ❌ Bug: Overpaying loan
        loan.repay(50);  // ❌ Bug: negative repayment

        // Reports (transactions not included)
        ReportGenerator report = new ReportGenerator(bank);
        report.printCustomerReports();
        report.printRichestCustomer();
    }
}
