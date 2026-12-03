package com.banking.main;
import com.banking.account.*;
import com.banking.customer.Customer;
import com.banking.repository.AccountRepository;
import com.banking.service.*;
import com.banking.transaction.*;
public class BankingApplication {
    public static void main(String[] args) {
        Customer customer = new Customer(
                1, "Ravi Kumar", "ravi@example.com", "9876543210");

        SavingsAccount savings = new SavingsAccount(
                "1001", "Ravi Kumar", 10000, 1000, 4);
        CurrentAccount current = new CurrentAccount(
                "1002", "Ravi Kumar", 5000, 2000);
        SalaryAccount salary = new SalaryAccount(
                "1003", "Ravi Kumar", 8000, 1000);

        AccountRepository<Account> repository = new AccountRepository<>();
        repository.addAccount(savings);
        repository.addAccount(current);
        repository.addAccount(salary);

        AccountService accountService = new AccountService(repository);
        TransactionService transactionService = new TransactionService();
        java.util.List<Transaction> transactionHistory =
                new java.util.ArrayList<>();

        try {
            customer.displayCustomerDetails();

            accountService.deposit(1001, 2000);
            Transaction deposit = new Transaction(
                    1, "1001", "Deposit", 2000);
            transactionService.addTransaction(deposit);
            transactionHistory.add(deposit);

            accountService.withdraw(1002, 1500);
            Transaction withdrawal = new Transaction(
                    2, "1002", "Withdrawal", 1500);
            transactionService.addTransaction(withdrawal);
            transactionHistory.add(withdrawal);

            accountService.transfer(1001, 1003, 1000);
            Transaction transfer = new Transaction(
                    3, "1001", "Transfer to 1003", 1000);
            transactionService.addTransaction(transfer);
            transactionHistory.add(transfer);

            repository.displayAccounts();
        } catch (com.banking.exception.InvalidAccountException exception) {
            System.out.println("Invalid account.");
        } catch (com.banking.exception.InsufficientBalanceException exception) {
            System.out.println(exception.getMessage());
        } finally {
            transactionService.sortByAmount();
            transactionHistory.sort(
                    java.util.Comparator.comparingDouble(Transaction::getAmount));
            transactionService.displayTransactions();

            com.banking.util.TransactionReport report =
                    new com.banking.util.TransactionReport();
            report.generateReport(transactionHistory);
        }
    }
}