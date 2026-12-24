package service;

import exception.AccountNotFoundException;
import model.Account;
import model.Transaction;
import repository.AccountRepository;
import repository.TransactionRepository;

/**
 * Business logic for moving money in and out of a single account.
 * Every successful operation is recorded as a Transaction.
 */
public class AccountService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public AccountService(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    public void deposit(String accountNumber, double amount) {
        Account account = findAccount(accountNumber);
        account.deposit(amount);
        transactionRepository.save(
                new Transaction(Transaction.Type.DEPOSIT, amount, account.getBalance()));
    }

    public void withdraw(String accountNumber, double amount) {
        Account account = findAccount(accountNumber);
        account.withdraw(amount);
        transactionRepository.save(
                new Transaction(Transaction.Type.WITHDRAWAL, amount, account.getBalance()));
    }

    public double getBalance(String accountNumber) {
        return findAccount(accountNumber).getBalance();
    }

    public Account getAccount(String accountNumber) {
        return findAccount(accountNumber);
    }

    private Account findAccount(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException(
                        "Account not found: " + accountNumber));
    }
}
