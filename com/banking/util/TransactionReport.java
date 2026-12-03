package com.banking.util;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import com.banking.transaction.Transaction;
public class TransactionReport {
    public void generateReport(List<Transaction> transactions) {
        try (FileWriter writer = new FileWriter("transactions.txt")) {
            for (Transaction transaction : transactions) {
                writer.write(transaction.toString());
                writer.write(System.lineSeparator());
            }
        } catch (IOException exception) {
            System.out.println("Unable to generate transaction report: "
                    + exception.getMessage());
        }
    }
}