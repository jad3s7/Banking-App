package banking.model;

import exception.InsufficientFundsException;
import model.Customer;
import model.SavingsAccount;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.within;

@DisplayName("Savings accounts")
class SavingsAccountTest {

    private Customer customer = new Customer("Alice", "CUST-1");

    @Test
    @DisplayName("applying interest grows the balance")
    void applyInterestGrowsBalance() {
        // ARRANGE
        SavingsAccount account = new SavingsAccount("ACC-1", customer, 1000.0, 0.05);

        // ACT
        account.applyInterest();

        // ASSERT
        assertThat(account.getBalance()).isCloseTo(1050.0, within(0.001));
    }

    @Test
    @DisplayName("interest is applied on top of the current balance")
    void applyInterestUsesCurrentBalance() {
        // ARRANGE
        SavingsAccount account = new SavingsAccount("ACC-1", customer, 1000.0, 0.05);
        account.deposit(500.0); // balance = 1500

        // ACT
        account.applyInterest();

        // ASSERT
        assertThat(account.getBalance()).isCloseTo(1575.0, within(0.001));
    }

    @Test
    @DisplayName("savings accounts cannot overdraw")
    void savingsCannotOverdraw() {
        // ARRANGE
        SavingsAccount account = new SavingsAccount("ACC-1", customer, 100.0, 0.05);

        // ACT + ASSERT
        assertThatThrownBy(() -> account.withdraw(150.0))
                .isInstanceOf(InsufficientFundsException.class);
    }

    @Test
    @DisplayName("getters return the values passed to the constructor")
    void gettersReturnConstructorValues() {
        // ARRANGE + ACT
        SavingsAccount account = new SavingsAccount("ACC-9", customer, 500.0, 0.03);

        // ASSERT
        assertThat(account.getAccountNumber()).isEqualTo("ACC-9");
        assertThat(account.getBalance()).isEqualTo(500.0);
        assertThat(account.getOwner()).isEqualTo(customer);
        assertThat(account.getInterestRate()).isEqualTo(0.03);
    }
}
