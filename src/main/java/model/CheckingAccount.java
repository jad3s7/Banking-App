package model;

/**
 * A checking account — may go negative down to its overdraft limit.
 */
public class CheckingAccount extends Account {

    private final double overdraftLimit;

    public CheckingAccount(String accountNumber, Customer owner, double balance, double overdraftLimit) {
        super(accountNumber, owner, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    protected double getMinimumBalance() {
        return -overdraftLimit;
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }
}
