package banking.service;

import exception.AccountNotFoundException;
import exception.InsufficientFundsException;
import model.CheckingAccount;
import model.Customer;
import model.Transaction;
import repository.AccountRepository;
import repository.TransactionRepository;
import service.AccountService;
import service.TransferService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("Transfers")
class TransferServiceTest {

    private AccountRepository accountRepository;
    private TransactionRepository transactionRepository;
    private AccountService accountService;
    private TransferService transferService;

    @BeforeEach
    void setUp() {
        accountRepository = new AccountRepository();
        transactionRepository = new TransactionRepository();
        accountService = new AccountService(accountRepository, transactionRepository);
        transferService = new TransferService(accountRepository, transactionRepository);
    }

    private CheckingAccount saveCheckingAccount(String number, double balance) {
        CheckingAccount account =
                new CheckingAccount(number, new Customer("Alice", "CUST-1"), balance, 0.0);
        accountRepository.save(account);
        return account;
    }

    @Test
    @DisplayName("money moves from one account to the other")
    void transferMovesMoney() {
        // ARRANGE
        saveCheckingAccount("ACC-1", 100.0);
        saveCheckingAccount("ACC-2", 0.0);

        // ACT
        transferService.transfer("ACC-1", "ACC-2", 40.0);

        // ASSERT
        assertThat(accountService.getBalance("ACC-1")).isEqualTo(60.0);
        assertThat(accountService.getBalance("ACC-2")).isEqualTo(40.0);
    }

    @Test
    @DisplayName("a transfer records transactions")
    void transferRecordsTransactions() {
        // ARRANGE
        saveCheckingAccount("ACC-1", 100.0);
        saveCheckingAccount("ACC-2", 0.0);

        // ACT
        transferService.transfer("ACC-1", "ACC-2", 40.0);

        // ASSERT
        assertThat(transactionRepository.findAll()).isNotEmpty();
        assertThat(transactionRepository.findAll())
                .anySatisfy(tx -> {
                    assertThat(tx.getType()).isEqualTo(Transaction.Type.WITHDRAWAL);
                    assertThat(tx.getAmount()).isEqualTo(40.0);
                    assertThat(tx.getBalanceAfter()).isEqualTo(60.0);
                })
                .anySatisfy(tx -> {
                    assertThat(tx.getType()).isEqualTo(Transaction.Type.DEPOSIT);
                    assertThat(tx.getAmount()).isEqualTo(40.0);
                    assertThat(tx.getBalanceAfter()).isEqualTo(40.0);
                });
    }

    @Test
    @DisplayName("a failed transfer moves no money at all")
    void failedTransferMovesNothing() {
        // ARRANGE
        saveCheckingAccount("ACC-1", 100.0);
        saveCheckingAccount("ACC-2", 0.0);

        // ACT + ASSERT
        assertThatThrownBy(() -> transferService.transfer("ACC-1", "ACC-2", 500.0))
                .isInstanceOf(InsufficientFundsException.class);

        // ASSERT (the important part!)
        assertThat(accountService.getBalance("ACC-1")).isEqualTo(100.0);
        assertThat(accountService.getBalance("ACC-2")).isEqualTo(0.0);
        // — this is why ORDER matters in transfer(): withdraw must
        //   happen before deposit, or money vanishes on failure.
        assertThat(transactionRepository.findAll()).isEmpty();
    }

    @Test
    @DisplayName("transferring from a missing account throws AccountNotFoundException")
    void missingSourceThrows() {
        // ARRANGE
        saveCheckingAccount("ACC-2", 0.0);

        // ACT + ASSERT
        assertThatThrownBy(() -> transferService.transfer("NOPE", "ACC-2", 10.0))
                .isInstanceOf(AccountNotFoundException.class);
        assertThat(accountService.getBalance("ACC-2")).isEqualTo(0.0);
    }

    @Test
    @DisplayName("transferring to a missing account throws AccountNotFoundException")
    void missingDestinationThrows() {
        // ARRANGE
        saveCheckingAccount("ACC-1", 100.0);

        // ACT + ASSERT
        assertThatThrownBy(() -> transferService.transfer("ACC-1", "NOPE", 10.0))
                .isInstanceOf(AccountNotFoundException.class);
        assertThat(accountService.getBalance("ACC-1")).isEqualTo(100.0);
    }

    @Test
    @DisplayName("a non-positive transfer amount throws BankingException")
    void invalidAmountThrows() {
        // ARRANGE
        saveCheckingAccount("ACC-1", 100.0);
        saveCheckingAccount("ACC-2", 0.0);

        // ACT + ASSERT
        assertThatThrownBy(() -> transferService.transfer("ACC-1", "ACC-2", 0.0))
                .isInstanceOf(exception.BankingException.class);
        assertThatThrownBy(() -> transferService.transfer("ACC-1", "ACC-2", -10.0))
                .isInstanceOf(exception.BankingException.class);

        // ASSERT — nothing moved
        assertThat(accountService.getBalance("ACC-1")).isEqualTo(100.0);
        assertThat(accountService.getBalance("ACC-2")).isEqualTo(0.0);
    }
}
