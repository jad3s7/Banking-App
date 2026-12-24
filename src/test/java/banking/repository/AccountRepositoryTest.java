package banking.repository;

import model.CheckingAccount;
import model.Customer;
import repository.AccountRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Account repository")
class AccountRepositoryTest {

    private AccountRepository repository;
    private Customer customer;

    @BeforeEach
    void setUp() {
        repository = new AccountRepository();
        customer = new Customer("Alice", "CUST-1");
    }

    @Test
    @DisplayName("save then findByAccountNumber returns the account")
    void saveAndFind() {
        // ARRANGE
        CheckingAccount account = new CheckingAccount("ACC-1", customer, 100.0, 50.0);

        // ACT
        repository.save(account);

        // ASSERT
        assertThat(repository.findByAccountNumber("ACC-1")).contains(account);
    }

    @Test
    @DisplayName("finding a missing account returns an empty Optional")
    void missingAccountReturnsEmpty() {
        // ACT + ASSERT
        assertThat(repository.findByAccountNumber("NOPE")).isEmpty();
    }

    @Test
    @DisplayName("saving an account with the same number replaces it")
    void saveReplacesExisting() {
        // ARRANGE
        CheckingAccount first = new CheckingAccount("ACC-1", customer, 100.0, 50.0);
        CheckingAccount second = new CheckingAccount("ACC-1", customer, 200.0, 50.0);

        // ACT
        repository.save(first);
        repository.save(second);

        // ASSERT
        assertThat(repository.findByAccountNumber("ACC-1")).contains(second);
        assertThat(repository.findAll()).hasSize(1);
    }

    @Test
    @DisplayName("findAll returns every saved account")
    void findAllReturnsAll() {
        // ARRANGE
        repository.save(new CheckingAccount("ACC-1", customer, 100.0, 0.0));
        repository.save(new CheckingAccount("ACC-2", customer, 200.0, 0.0));

        // ACT + ASSERT
        assertThat(repository.findAll()).hasSize(2);
    }

    @Test
    @DisplayName("a fresh repository is empty")
    void newRepositoryIsEmpty() {
        // ACT + ASSERT
        assertThat(repository.findAll()).isEmpty();
    }
}
