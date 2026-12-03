package com.banking.repository;
import java.util.HashMap;
import java.util.Map;
import com.banking.account.Account;
public class AccountRepository<T extends Account> {
    private Map<Integer, T> accounts = new HashMap<>();
    public void addAccount(T account) {
        int accountNumber = Integer.parseInt(account.getAccountNumber());
        accounts.put(accountNumber, account);
    }
    public T findAccount(int accountNumber) {
        return accounts.get(accountNumber);
    }
    public void deleteAccount(int accountNumber) {
        accounts.remove(accountNumber);
    }
    public void displayAccounts() {
        for (T account : accounts.values()) {
            account.displayAccountDetails();
        }
    }
}