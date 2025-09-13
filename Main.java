public class Main {
    public static void main(String[] args) {
        Account acc1 = new Account("Kush", 1000);
        Account acc2 = new Account("Ribhav", 500);
        Bank bank = new Bank();

        bank.addAccount(acc1);
        bank.addAccount(acc2);

        // Valid deposit
        acc1.deposit(200);

        // Invalid withdrawal (handled)
        try {
            acc2.withdraw(600);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Invalid transfer (negative)
        try {
            bank.transfer("Kush", "Ribhav", -50);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Transaction history test
        acc1.showTransactions();

        // BUG: getTotalDeposited() logic is broken
        System.out.println("Total Deposited in Kush: " + acc1.getHistory().getTotalDeposited());
    }
}
