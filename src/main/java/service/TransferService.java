package service;

import exception.AccountNotFoundException;
import exception.BankingException;
import model.Account;
import model.Transaction;
import repository.AccountRepository;
import repository.TransactionRepository;

/**
 * Business logic for moving money between two accounts.
 * The withdrawal happens first: if it fails, nothing moves and
 * no transactions are recorded.
 */
public class TransferService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public TransferService(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    public void transfer(String fromAccountNumber, String toAccountNumber, double amount) {
        if (amount <= 0) {
            throw new BankingException("Transfer amount must be positive");
        }
        Account from = findAccount(fromAccountNumber);
        Account to = findAccount(toAccountNumber);

        from.withdraw(amount);
        transactionRepository.save(
                new Transaction(Transaction.Type.WITHDRAWAL, amount, from.getBalance()));

        to.deposit(amount);
        transactionRepository.save(
                new Transaction(Transaction.Type.DEPOSIT, amount, to.getBalance()));
    }

    private Account findAccount(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException(
                        "Account not found: " + accountNumber));
    }
}
