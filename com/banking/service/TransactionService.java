package com.banking.service;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Comparator;
import java.util.List;
import com.banking.transaction.Transaction;
public class TransactionService {
    private List<Transaction> transactions = new ArrayList<>();
    private Queue<Transaction> pendingTransactions = new LinkedList<>();
    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }
    public void displayTransactions() {
        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
    }
    public void addPendingTransaction(Transaction transaction) {
        pendingTransactions.offer(transaction);
    }
    public void processTransactions() {
        Transaction transaction;
        while ((transaction = pendingTransactions.poll()) != null) {
            transactions.add(transaction);
        }
    }
    public void sortByAmount() {
        transactions.sort(Comparator.comparingDouble(Transaction::getAmount));
    }
}