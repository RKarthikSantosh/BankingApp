package com.banking.transaction;
import java.time.LocalDateTime;
public class Transaction {
    private int transactionId;
    private String accountNumber;
    private String transactionType;
    private double amount;
    private LocalDateTime transactionDate;

    public Transaction(int transactionId, String accountNumber,
                       String transactionType, double amount) {
        this(transactionId, accountNumber, transactionType, amount,
             LocalDateTime.now());
    }

    public Transaction(int transactionId, String accountNumber, String transactionType, double amount, LocalDateTime transactionDate){
        this.transactionId = transactionId;
        this.accountNumber = accountNumber;
        this.transactionType = transactionType;
        this.amount = amount;
        this.transactionDate = transactionDate;
    }

    public int getTransactionId(){
        return transactionId;
    }

    public void setTransactionId(int transactionId){
        this.transactionId = transactionId;
    }

    public String getAccountNumber(){
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber){
        this.accountNumber = accountNumber;
    }

    public String getTransactionType(){
        return transactionType;
    }

    public void setTransactionType(String transactionType){
        this.transactionType = transactionType;
    }

    public double getAmount(){
        return amount;
    }

    public void setAmount(double amount){
        this.amount = amount;
    }

    public LocalDateTime getTransactionDate(){
        return transactionDate;
    }

    public void setTransactionDate(LocalDateTime transactionDate){
        this.transactionDate = transactionDate;
    }

    @Override
    public String toString(){
        return "Transaction ID: " + transactionId
                + ", Account Number: " + accountNumber
                + ", Type: " + transactionType
                + ", Amount: " + amount
                + ", Date: " + transactionDate;
    }
}