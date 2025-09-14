public class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount(String name, double balance, double interestRate) {
        super(name, balance);
        this.interestRate = interestRate;
    }

    public void applyInterest() {
        if (interestRate < 0) {
            throw new IllegalArgumentException("Interest rate cannot be negative");
        }
        double interest = balance * interestRate; // ❌ Bug: negative interest reduces balance
        balance += interest;
        transactions.add(new Transaction("INTEREST", interest));
    }
}
