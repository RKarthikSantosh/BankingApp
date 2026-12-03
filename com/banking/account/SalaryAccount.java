package com.banking.account;
import com.banking.exception.InsufficientBalanceException;
public class SalaryAccount extends Account {
    private double minimumBalance;

    public SalaryAccount(String accountNumber, String accountHolder,
                         double balance, double minimumBalance) {
        super(accountNumber, accountHolder, balance);
        this.minimumBalance = minimumBalance;
    }

    public SalaryAccount(String accountNumber, String accountHolder,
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
        if (balanceAfterWithdrawal < minimumBalance) {
            throw new InsufficientBalanceException(
                    "Insufficient balance. Minimum balance must be maintained.");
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