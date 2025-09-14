public class Loan {
    private String borrower;
    private double amount;
    private double interestRate;

    public Loan(String borrower, double amount, double interestRate) {
        this.borrower = borrower;
        this.amount = amount;
        this.interestRate = interestRate;
    }

    // ❌ Bug: missing return type
    public void repay(double payment) {
        if (payment <= 0) {
            throw new IllegalArgumentException("Payment must be positive");
        }
        else if (payment > amount) { // ❌ Bug: allows overpayment
            amount = 0;
        } else {
            amount -= payment;
        }
    }

    public double getOutstanding() {
        return amount;
    }

    public String getBorrower() {
        return borrower;
    }
}
