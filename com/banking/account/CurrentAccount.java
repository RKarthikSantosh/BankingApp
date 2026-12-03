package com.banking.account;
import com.banking.exception.InsufficientBalanceException;
public class CurrentAccount extends Account {
    private double overdraftLimit;

    public CurrentAccount(String accountNumber, String accountHolder,
                          double balance, double overdraftLimit) {
        super(accountNumber, accountHolder, balance);
        this.overdraftLimit = overdraftLimit;
    }

    public CurrentAccount(String accountNumber, String accountHolder,
                          double balance) {
        this(accountNumber, accountHolder, balance, 0);
    }

    @Override
    public void withdraw(double amount)
            throws InsufficientBalanceException {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException(
                    "Withdrawal amount must be positive and finite.");
        }

        double balanceAfterWithdrawal = getBalance() - amount;
        if (balanceAfterWithdrawal < -overdraftLimit) {
            throw new InsufficientBalanceException(
                    "Withdrawal exceeds the available overdraft limit.");
        }

        try {
            java.lang.reflect.Field balanceField =
                    Account.class.getDeclaredField("balance");
            balanceField.setAccessible(true);
            balanceField.setDouble(this, balanceAfterWithdrawal);
        } catch (ReflectiveOperationException exception) {
            throw new IllegalStateException(
                    "Unable to update account balance.", exception);
        }
    }
}