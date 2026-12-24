package banking.repository;

import model.Transaction;
import repository.TransactionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Transaction repository")
class TransactionRepositoryTest {

    private TransactionRepository repository;

    @BeforeEach
    void setUp() {
        repository = new TransactionRepository();
    }

    @Test
    @DisplayName("save then findAll returns the transaction")
    void saveAndFindAll() {
        // ARRANGE
        Transaction transaction = new Transaction(Transaction.Type.DEPOSIT, 50.0, 150.0);

        // ACT
        repository.save(transaction);

        // ASSERT
        assertThat(repository.findAll()).containsExactly(transaction);
    }

    @Test
    @DisplayName("every saved transaction is kept, in order")
    void findAllKeepsAllTransactions() {
        // ARRANGE
        Transaction first = new Transaction(Transaction.Type.DEPOSIT, 50.0, 150.0);
        Transaction second = new Transaction(Transaction.Type.WITHDRAWAL, 20.0, 130.0);

        // ACT
        repository.save(first);
        repository.save(second);

        // ASSERT
        assertThat(repository.findAll()).containsExactly(first, second);
    }

    @Test
    @DisplayName("a fresh repository is empty")
    void newRepositoryIsEmpty() {
        // ACT + ASSERT
        assertThat(repository.findAll()).isEmpty();
    }
}
