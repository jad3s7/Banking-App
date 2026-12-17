package banking.model;

import exception.BankingException;
import exception.InsufficientFundsException;
import model.CheckingAccount;
import model.Customer;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("Checking accounts")
class CheckingAccountTest {

    private Customer customer = new Customer("Alice", "CUST-1");

    @Test
    @DisplayName("depositing money increases the balance")
    void depositIncreasesBalance() {
        // ARRANGE
        CheckingAccount account = new CheckingAccount("ACC-1", customer, 100.0, 0.0);

        // ACT
        account.deposit(50.0);

        // ASSERT
        assertThat(account.getBalance()).isEqualTo(150.0);
    }

    @Test
    @DisplayName("withdrawing money decreases the balance")
    void withdrawDecreasesBalance() {
        // ARRANGE
        CheckingAccount account = new CheckingAccount("ACC-1", customer, 100.0, 0.0);

        // ACT
        account.withdraw(30.0);

        // ASSERT
        assertThat(account.getBalance()).isEqualTo(70.0);
    }

    @Test
    @DisplayName("withdrawing more than the balance throws InsufficientFundsException")
    void withdrawTooMuchThrows() {
        // ARRANGE
        CheckingAccount account = new CheckingAccount("ACC-1", customer, 100.0, 0.0);

        // ACT + ASSERT (one step — AssertJ checks the exception was thrown)
        assertThatThrownBy(() -> account.withdraw(150.0))
                .isInstanceOf(InsufficientFundsException.class);
    }

    @Test
    @DisplayName("a checking account can go negative down to its overdraft limit")
    void overdraftIsAllowedUpToLimit() {
        // ARRANGE
        CheckingAccount account = new CheckingAccount("ACC-1", customer, 100.0, 50.0);

        // ACT
        account.withdraw(120.0);  // balance becomes -20.0, within the limit

        // ASSERT
        assertThat(account.getBalance()).isEqualTo(-20.0);
    }

    @Test
    @DisplayName("withdrawing past the overdraft limit throws")
    void overdraftLimitIsEnforced() {
        // ARRANGE
        CheckingAccount account = new CheckingAccount("ACC-1", customer, 100.0, 50.0);

        // ACT + ASSERT
        assertThatThrownBy(() -> account.withdraw(200.0))
                .isInstanceOf(InsufficientFundsException.class);
    }

    @Test
    @DisplayName("depositing zero or negative money throws BankingException")
    void invalidDepositThrows() {
        // ARRANGE
        CheckingAccount account = new CheckingAccount("ACC-1", customer, 100.0, 0.0);

        // ACT + ASSERT
        assertThatThrownBy(() -> account.deposit(0))
                .isInstanceOf(BankingException.class);
    }

    @Test
    @DisplayName("withdrawing zero or negative money throws BankingException")
    void invalidWithdrawalThrows() {
        // ARRANGE
        CheckingAccount account = new CheckingAccount("ACC-1", customer, 100.0, 0.0);

        // ACT + ASSERT
        assertThatThrownBy(() -> account.withdraw(-10.0))
                .isInstanceOf(BankingException.class);
    }

    @Test
    @DisplayName("getters return the values passed to the constructor")
    void gettersReturnConstructorValues() {
        // ARRANGE + ACT
        CheckingAccount account = new CheckingAccount("ACC-42", customer, 250.0, 75.0);

        // ASSERT
        assertThat(account.getAccountNumber()).isEqualTo("ACC-42");
        assertThat(account.getBalance()).isEqualTo(250.0);
        assertThat(account.getOwner()).isEqualTo(customer);
        assertThat(account.getOverdraftLimit()).isEqualTo(75.0);
    }
}
