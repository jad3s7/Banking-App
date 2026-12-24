package model;

import exception.BankingException;
import exception.InsufficientFundsException;

/**
 * Base class for all account types.
 * Holds the balance and enforces the basic money-movement rules;
 * subclasses customize how far an account may go negative.
 */
public abstract class Account {

    private final String accountNumber;
    private double balance;
    private final Customer owner;

    public Account(String accountNumber, Customer owner, double balance) {
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new BankingException("Deposit amount must be positive");
        }
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new BankingException("Withdrawal amount must be positive");
        }
        if (balance - amount < getMinimumBalance()) {
            throw new InsufficientFundsException("Insufficient funds in account " + accountNumber);
        }
        balance -= amount;
    }

    /**
     * The lowest balance this account type is allowed to reach.
     * Checking accounts override this with their overdraft limit.
     */
    protected double getMinimumBalance() {
        return 0.0;
    }

    /**
     * Adds money to the balance without validation — used internally
     * for things like interest, where the amount is computed, not requested.
     */
    protected void credit(double amount) {
        balance += amount;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public Customer getOwner() {
        return owner;
    }
}
