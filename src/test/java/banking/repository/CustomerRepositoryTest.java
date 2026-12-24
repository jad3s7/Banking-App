package banking.repository;

import model.Customer;
import repository.CustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Customer repository")
class CustomerRepositoryTest {

    private CustomerRepository repository;

    @BeforeEach
    void setUp() {
        repository = new CustomerRepository();
    }

    @Test
    @DisplayName("save then findById returns the customer")
    void saveAndFind() {
        // ARRANGE
        Customer customer = new Customer("Alice", "CUST-1");

        // ACT
        repository.save(customer);

        // ASSERT
        assertThat(repository.findById("CUST-1")).contains(customer);
    }

    @Test
    @DisplayName("finding a missing customer returns an empty Optional")
    void missingCustomerReturnsEmpty() {
        // ACT + ASSERT
        assertThat(repository.findById("NOPE")).isEmpty();
    }

    @Test
    @DisplayName("saving a customer with the same id replaces it")
    void saveReplacesExisting() {
        // ARRANGE
        Customer first = new Customer("Alice", "CUST-1");
        Customer second = new Customer("Alicia", "CUST-1");

        // ACT
        repository.save(first);
        repository.save(second);

        // ASSERT
        assertThat(repository.findById("CUST-1")).contains(second);
        assertThat(repository.findAll()).hasSize(1);
    }

    @Test
    @DisplayName("findAll returns every saved customer")
    void findAllReturnsAll() {
        // ARRANGE
        repository.save(new Customer("Alice", "CUST-1"));
        repository.save(new Customer("Bob", "CUST-2"));

        // ACT + ASSERT
        assertThat(repository.findAll()).hasSize(2);
    }
}
