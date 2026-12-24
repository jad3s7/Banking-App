package service;

import model.CheckingAccount;
import model.Customer;
import model.SavingsAccount;
import repository.AccountRepository;
import repository.CustomerRepository;

/**
 * High-level API: create customers, open accounts, check balances,
 * and transfer money. Generates ids and wires the lower-level services.
 */
public class BankService {

    private final CustomerRepository customerRepository;
    private final AccountRepository accountRepository;
    private final AccountService accountService;
    private final TransferService transferService;

    public BankService(CustomerRepository customerRepository,
                       AccountRepository accountRepository,
                       AccountService accountService,
                       TransferService transferService) {
        this.customerRepository = customerRepository;
        this.accountRepository = accountRepository;
        this.accountService = accountService;
        this.transferService = transferService;
    }

    public Customer createCustomer(String name) {
        String customerId = "CUST-" + (customerRepository.findAll().size() + 1);
        Customer customer = new Customer(name, customerId);
        customerRepository.save(customer);
        return customer;
    }

    public CheckingAccount openCheckingAccount(Customer customer, double initialDeposit, double overdraftLimit) {
        CheckingAccount account = new CheckingAccount(
                nextAccountNumber(), customer, 0.0, overdraftLimit);
        accountRepository.save(account);
        customer.addAccount(account);
        if (initialDeposit != 0.0) {
            accountService.deposit(account.getAccountNumber(), initialDeposit);
        }
        return account;
    }

    public SavingsAccount openSavingsAccount(Customer customer, double initialDeposit, double interestRate) {
        SavingsAccount account = new SavingsAccount(
                nextAccountNumber(), customer, 0.0, interestRate);
        accountRepository.save(account);
        customer.addAccount(account);
        if (initialDeposit != 0.0) {
            accountService.deposit(account.getAccountNumber(), initialDeposit);
        }
        return account;
    }

    public double getBalance(String accountNumber) {
        return accountService.getBalance(accountNumber);
    }

    public void transfer(String fromAccountNumber, String toAccountNumber, double amount) {
        transferService.transfer(fromAccountNumber, toAccountNumber, amount);
    }

    private String nextAccountNumber() {
        return "ACC-" + (accountRepository.findAll().size() + 1);
    }
}
