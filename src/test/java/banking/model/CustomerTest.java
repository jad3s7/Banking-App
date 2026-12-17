package banking.model;

import model.CheckingAccount;
import model.Customer;
import model.SavingsAccount;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Customers")
class CustomerTest {

    @Test
    @DisplayName("a new customer has a name, an id, and no accounts")
    void newCustomerStartsEmpty() {
        // ARRANGE — nothing needed yet

        // ACT
        Customer customer = new Customer("Alice", "CUST-1");

        // ASSERT
        assertThat(customer.getName()).isEqualTo("Alice");
        assertThat(customer.getCustomerId()).isEqualTo("CUST-1");
        assertThat(customer.getAccounts()).isEmpty();
    }

    @Test
    @DisplayName("a customer can own multiple accounts")
    void customerCanOwnMultipleAccounts() {
        // ARRANGE
        Customer customer = new Customer("Alice", "CUST-1");
        CheckingAccount checking = new CheckingAccount("ACC-1", customer, 100.0, 50.0);
        SavingsAccount savings = new SavingsAccount("ACC-2", customer, 200.0, 0.05);

        // ACT
        customer.addAccount(checking);
        customer.addAccount(savings);

        // ASSERT
        assertThat(customer.getAccounts()).hasSize(2);
        assertThat(customer.getAccounts()).containsExactly(checking, savings);
    }
}
