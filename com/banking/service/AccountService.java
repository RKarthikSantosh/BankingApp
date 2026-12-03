package com.banking.service;
import com.banking.account.Account;
import com.banking.repository.AccountRepository;
import com.banking.exception.*;
public class AccountService {
    private AccountRepository<Account> repository;

    public AccountService(AccountRepository<Account> repository) {
        this.repository = repository;
    }

    public void createAccount(Account account) {
        repository.addAccount(account);
    }

    public Account findAccount(int accountNumber)
            throws InvalidAccountException {
        Account account = repository.findAccount(accountNumber);
        if (account == null) {
            throw new InvalidAccountException();
        }
        return account;
    }

    public void deposit(int accountNumber, double amount)
            throws InvalidAccountException {
        Account account = findAccount(accountNumber);
        account.deposit(amount);
    }

    public void withdraw(int accountNumber, double amount)
            throws InvalidAccountException, InsufficientBalanceException {
        Account account = findAccount(accountNumber);
        account.withdraw(amount);
    }

    public void transfer(int fromAccount, int toAccount, double amount)
            throws InvalidAccountException, InsufficientBalanceException {
        Account source = findAccount(fromAccount);
        Account destination = findAccount(toAccount);

        source.withdraw(amount);
        destination.deposit(amount);
    }

    public void transfer(int fromAccount, int toAccount, double amount,
                         String remarks)
            throws InvalidAccountException, InsufficientBalanceException {
        transfer(fromAccount, toAccount, amount);
    }
}