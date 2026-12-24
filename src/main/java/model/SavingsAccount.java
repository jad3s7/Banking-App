package model;

/**
 * A savings account — cannot overdraw, earns interest over time.
 */
public class SavingsAccount extends Account {

    private final double interestRate;

    public SavingsAccount(String accountNumber, Customer owner, double balance, double interestRate) {
        super(accountNumber, owner, balance);
        this.interestRate = interestRate;
    }

    /**
     * Adds one period of interest on top of the current balance.
     */
    public void applyInterest() {
        credit(getBalance() * interestRate);
    }

    public double getInterestRate() {
        return interestRate;
    }
}
