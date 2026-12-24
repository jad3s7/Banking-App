package model;

import java.util.ArrayList;
import java.util.List;

/**
 * A person who owns one or more accounts.
 */
public class Customer {

    private final String name;
    private final String customerId;
    private final List<Account> accounts = new ArrayList<>();

    public Customer(String name, String customerId) {
        this.name = name;
        this.customerId = customerId;
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public String getName() {
        return name;
    }

    public String getCustomerId() {
        return customerId;
    }

    public List<Account> getAccounts() {
        return accounts;
    }
}
