//package banking.service;
//
//import model.CheckingAccount;
//import model.Customer;
//import model.SavingsAccount;
//import repository.AccountRepository;
//import repository.CustomerRepository;
//import repository.TransactionRepository;
//import service.AccountService;
//import service.BankService;
//import service.TransferService;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.DisplayName;
//import org.junit.jupiter.api.Test;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.assertj.core.api.Assertions.assertThatThrownBy;
//import static org.assertj.core.api.Assertions.within;
//
//import exception.AccountNotFoundException;
//
///**
// * End-to-end tests: use BankService the way BankingApp.main would.
// * These test the WHOLE system working together.
// */
//@DisplayName("Bank service")
//class BankServiceTest {
//
//    private CustomerRepository customerRepository;
//    private AccountRepository accountRepository;
//    private TransactionRepository transactionRepository;
//    private BankService bankService;
//
//    @BeforeEach
//    void setUp() {
//        // TODO: create repositories, AccountService, TransferService,
//        //       then BankService — the full wiring, same as BankingApp.main
//        customerRepository = new CustomerRepository();
//        accountRepository = new AccountRepository();
//        transactionRepository = new TransactionRepository();
//        AccountService accountService = new AccountService(accountRepository, transactionRepository);
//        TransferService transferService = new TransferService(accountRepository, transactionRepository);
//        bankService = new BankService(customerRepository, accountRepository,
//                accountService, transferService);
//    }
//
//    @Test
//    @DisplayName("a customer can open accounts and move money")
//    void customerJourney() {
//        // ACT
//        Customer alice = bankService.createCustomer("Alice");
//        CheckingAccount checking = bankService.openCheckingAccount(alice, 100.0, 50.0);
//        SavingsAccount savings = bankService.openSavingsAccount(alice, 50.0, 0.05);
//
//        // ASSERT
//        assertThat(alice.getAccounts()).hasSize(2);
//        assertThat(bankService.getBalance(checking.getAccountNumber())).isEqualTo(100.0);
//        assertThat(bankService.getBalance(savings.getAccountNumber())).isEqualTo(50.0);
//
//        // move money between her accounts through the whole system
//        bankService.transfer(checking.getAccountNumber(), savings.getAccountNumber(), 40.0);
//        assertThat(bankService.getBalance(checking.getAccountNumber())).isEqualTo(60.0);
//        assertThat(bankService.getBalance(savings.getAccountNumber())).isEqualTo(90.0);
//    }
//
//    @Test
//    @DisplayName("an initial deposit is recorded as a transaction")
//    void initialDepositIsRecorded() {
//        // ACT
//        Customer alice = bankService.createCustomer("Alice");
//        bankService.openCheckingAccount(alice, 100.0, 50.0);
//
//        // ASSERT
//        assertThat(transactionRepository.findAll()).hasSize(1);
//        assertThat(transactionRepository.findAll().get(0).getAmount()).isEqualTo(100.0);
//    }
//
//    @Test
//    @DisplayName("an account opened with zero deposit records no transaction")
//    void zeroInitialDepositRecordsNothing() {
//        // ACT
//        Customer alice = bankService.createCustomer("Alice");
//        bankService.openCheckingAccount(alice, 0.0, 50.0);
//
//        // ASSERT
//        assertThat(transactionRepository.findAll()).isEmpty();
//    }
//
//    @Test
//    @DisplayName("customers get unique ids and account numbers")
//    void generatedIdsAreUnique() {
//        // ACT
//        Customer customer1 = bankService.createCustomer("Alice");
//        Customer customer2 = bankService.createCustomer("Bob");
//        CheckingAccount account1 = bankService.openCheckingAccount(customer1, 0.0, 0.0);
//        CheckingAccount account2 = bankService.openCheckingAccount(customer2, 0.0, 0.0);
//
//        // ASSERT
//        assertThat(customer1.getCustomerId()).isNotEqualTo(customer2.getCustomerId());
//        assertThat(account1.getAccountNumber()).isNotEqualTo(account2.getAccountNumber());
//    }
//
//    @Test
//    @DisplayName("created customers and accounts are stored in the repositories")
//    void createdEntitiesAreStored() {
//        // ACT
//        Customer alice = bankService.createCustomer("Alice");
//        CheckingAccount checking = bankService.openCheckingAccount(alice, 10.0, 0.0);
//
//        // ASSERT
//        assertThat(customerRepository.findById(alice.getCustomerId())).contains(alice);
//        assertThat(accountRepository.findByAccountNumber(checking.getAccountNumber()))
//                .contains(checking);
//    }
//
//    @Test
//    @DisplayName("getBalance on a missing account throws AccountNotFoundException")
//    void missingAccountBalanceThrows() {
//        // ACT + ASSERT
//        assertThatThrownBy(() -> bankService.getBalance("NOPE"))
//                .isInstanceOf(AccountNotFoundException.class);
//    }
//
//    @Test
//    @DisplayName("saving interest rate and overdraft limit round-trip through the accounts")
//    void accountTypesKeepTheirSpecialFields() {
//        // ACT
//        Customer alice = bankService.createCustomer("Alice");
//        CheckingAccount checking = bankService.openCheckingAccount(alice, 100.0, 50.0);
//        SavingsAccount savings = bankService.openSavingsAccount(alice, 100.0, 0.05);
//
//        // ASSERT
//        assertThat(checking.getOverdraftLimit()).isEqualTo(50.0);
//        assertThat(savings.getInterestRate()).isEqualTo(0.05);
//    }
//}
