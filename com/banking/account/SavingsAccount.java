package com.banking.account;
import com.banking.exception.InsufficientBalanceException;

public class SavingsAccount extends Account {
    private double minimumBalance;
    private double interestRate;

    public SavingsAccount(String accountNumber, String accountHolder,
                          double balance, double minimumBalance,
                          double interestRate) {
        super(accountNumber, accountHolder, balance);
        this.minimumBalance = minimumBalance;
        this.interestRate = interestRate;
    }

    public SavingsAccount(String accountNumber, String accountHolder,
                          double balance) {
        this(accountNumber, accountHolder, balance, 0, 0);
    }

    @Override
    public void withdraw(double amount) throws InsufficientBalanceException {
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

    public double calculateInterest() {
        return getBalance() * interestRate / 100;
    }
}
