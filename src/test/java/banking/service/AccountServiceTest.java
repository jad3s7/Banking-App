package banking.service;

import exception.AccountNotFoundException;
import exception.BankingException;
import exception.InsufficientFundsException;
import model.CheckingAccount;
import model.Customer;
import model.Transaction;
import repository.AccountRepository;
import repository.TransactionRepository;
import service.AccountService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("Account service")
class AccountServiceTest {

    private AccountRepository accountRepository;
    private TransactionRepository transactionRepository;
    private AccountService accountService;

    @BeforeEach
    void setUp() {
        // Runs before EVERY test — fresh objects each time,
        // so tests can't contaminate each other.
        accountRepository = new AccountRepository();
        transactionRepository = new TransactionRepository();
        accountService = new AccountService(accountRepository, transactionRepository);
    }

    private CheckingAccount saveCheckingAccount(String number, double balance) {
        CheckingAccount account =
                new CheckingAccount(number, new Customer("Alice", "CUST-1"), balance, 0.0);
        accountRepository.save(account);
        return account;
    }

    @Test
    @DisplayName("deposit increases balance and records a transaction")
    void depositRecordsTransaction() {
        // ARRANGE
        saveCheckingAccount("ACC-1", 100.0);

        // ACT
        accountService.deposit("ACC-1", 50.0);

        // ASSERT
        assertThat(accountService.getBalance("ACC-1")).isEqualTo(150.0);
        assertThat(transactionRepository.findAll()).hasSize(1);
        Transaction tx = transactionRepository.findAll().get(0);
        assertThat(tx.getType()).isEqualTo(Transaction.Type.DEPOSIT);
        assertThat(tx.getAmount()).isEqualTo(50.0);
        assertThat(tx.getBalanceAfter()).isEqualTo(150.0);
    }

    @Test
    @DisplayName("withdraw decreases balance and records a transaction")
    void withdrawRecordsTransaction() {
        // ARRANGE
        saveCheckingAccount("ACC-1", 100.0);

        // ACT
        accountService.withdraw("ACC-1", 30.0);

        // ASSERT
        assertThat(accountService.getBalance("ACC-1")).isEqualTo(70.0);
        assertThat(transactionRepository.findAll()).hasSize(1);
        Transaction tx = transactionRepository.findAll().get(0);
        assertThat(tx.getType()).isEqualTo(Transaction.Type.WITHDRAWAL);
        assertThat(tx.getAmount()).isEqualTo(30.0);
        assertThat(tx.getBalanceAfter()).isEqualTo(70.0);
    }

    @Test
    @DisplayName("a failed withdrawal records no transaction")
    void failedWithdrawalRecordsNothing() {
        // ARRANGE
        saveCheckingAccount("ACC-1", 100.0);

        // ACT + ASSERT
        assertThatThrownBy(() -> accountService.withdraw("ACC-1", 500.0))
                .isInstanceOf(InsufficientFundsException.class);

        // ASSERT
        assertThat(accountService.getBalance("ACC-1")).isEqualTo(100.0);
        assertThat(transactionRepository.findAll()).isEmpty();
    }

    @Test
    @DisplayName("an invalid deposit records no transaction")
    void invalidDepositRecordsNothing() {
        // ARRANGE
        saveCheckingAccount("ACC-1", 100.0);

        // ACT + ASSERT
        assertThatThrownBy(() -> accountService.deposit("ACC-1", -50.0))
                .isInstanceOf(BankingException.class);

        // ASSERT
        assertThat(accountService.getBalance("ACC-1")).isEqualTo(100.0);
        assertThat(transactionRepository.findAll()).isEmpty();
    }

    @Test
    @DisplayName("operating on a missing account throws AccountNotFoundException")
    void missingAccountThrows() {
        // ACT + ASSERT
        assertThatThrownBy(() -> accountService.getBalance("NOPE"))
                .isInstanceOf(AccountNotFoundException.class);
        assertThatThrownBy(() -> accountService.deposit("NOPE", 10.0))
                .isInstanceOf(AccountNotFoundException.class);
        assertThatThrownBy(() -> accountService.withdraw("NOPE", 10.0))
                .isInstanceOf(AccountNotFoundException.class);
    }

    @Test
    @DisplayName("getAccount returns the stored account")
    void getAccountReturnsAccount() {
        // ARRANGE
        CheckingAccount account = saveCheckingAccount("ACC-1", 100.0);

        // ACT + ASSERT
        assertThat(accountService.getAccount("ACC-1")).isSameAs(account);
    }
}
