package model;

import java.util.ArrayList;
import java.util.List;

/**
 * A bank customer — a person who owns accounts.
 */
public class Customer {

    private String name;
    private String customerId;
    private List<Account> accounts;

    public Customer(String name, String customerId) {
        // TODO pseudocode:
        this.name = name;
        this.customerId = customerId;
        this.accounts = new ArrayList<>();

        // 1. save name and customerId
        // 2. IMPORTANT: initialize accounts to a new empty list
        //    (hint: new ArrayList<>())
        //    If you skip this, addAccount will crash with NullPointerException.
    }

    /**
     * Give this customer a new account.
     */
    public void addAccount(Account account) {
        // TODO: add the account to the accounts list
        accounts.add(account);
    }

    public String getName() {
        // TODO: return the name field
        return name;
    }

    public String getCustomerId() {
        // TODO: return the customerId field
        return customerId;
    }

    public List<Account> getAccounts() {
        // TODO: return the accounts list
        return accounts;
    }
}
