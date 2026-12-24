package banking;

import model.CheckingAccount;
import model.Customer;
import model.SavingsAccount;
import repository.AccountRepository;
import repository.CustomerRepository;
import repository.TransactionRepository;
import service.AccountService;
import service.BankService;
import service.TransferService;

/**
 * The entry point — where the program starts.
 * Wires everything together and runs a small demo.
 */
public class BankingApp {

    public static void main(String[] args) {
        // 1. storage
        CustomerRepository customerRepository = new CustomerRepository();
        AccountRepository accountRepository = new AccountRepository();
        TransactionRepository transactionRepository = new TransactionRepository();

        // 2. services
        AccountService accountService = new AccountService(accountRepository, transactionRepository);
        TransferService transferService = new TransferService(accountRepository, transactionRepository);

        // 3. high-level API
        BankService bankService = new BankService(
                customerRepository, accountRepository, accountService, transferService);

        // 4-5. a customer with a checking and a savings account
        Customer alice = bankService.createCustomer("Alice");
        CheckingAccount checking = bankService.openCheckingAccount(alice, 100.0, 50.0);
        SavingsAccount savings = bankService.openSavingsAccount(alice, 50.0, 0.05);

        // 6. deposit some money
        accountService.deposit(checking.getAccountNumber(), 25.0);

        // 7. transfer money between her accounts
        bankService.transfer(checking.getAccountNumber(), savings.getAccountNumber(), 40.0);

        // 8. print the balances
        System.out.println("Customer: " + alice.getName() + " (" + alice.getCustomerId() + ")");
        System.out.println("Checking " + checking.getAccountNumber()
                + " balance: " + bankService.getBalance(checking.getAccountNumber()));
        System.out.println("Savings  " + savings.getAccountNumber()
                + " balance: " + bankService.getBalance(savings.getAccountNumber()));
        System.out.println("Transactions recorded: " + transactionRepository.findAll().size());
    }
}
