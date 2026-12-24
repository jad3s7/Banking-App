package repository;

import model.Transaction;

import java.util.ArrayList;
import java.util.List;

/**
 * In-memory storage for transactions — an append-only log,
 * kept in the order transactions happened.
 */
public class TransactionRepository {

    private final List<Transaction> transactions = new ArrayList<>();

    public void save(Transaction transaction) {
        transactions.add(transaction);
    }

    public List<Transaction> findAll() {
        return new ArrayList<>(transactions);
    }
}
