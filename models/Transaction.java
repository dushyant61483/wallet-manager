package models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class Transaction {
    public enum TransactionType {
        CREDIT,
        DEBIT,
        TRANSFER_IN,
        TRANSFER_OUT,
    }

    public enum TransactionStatus {
        SUCCESS,
        FAILED,
    }

    private final String transactionID;
    private final double amount;
    private final TransactionType type;
    private final TransactionStatus status;
    private final LocalDateTime time;
    private final String description;

    public Transaction(double amount, TransactionType type, TransactionStatus status, String description) {
        this.transactionID = "TXN-"+UUID.randomUUID().toString().substring(0,8).toUpperCase();
        this.amount = amount;
        this.type = type;
        this.status = status;
        this.time = LocalDateTime.now();
        this.description = description;
    }

    public String getTransactionID() {
        return transactionID;
    }

    public double getAmount() {
        return amount;
    }

    public TransactionType getType() {
        return type;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return String.format("[%s] %s | %-12s | ₹%.2f | %-7s | %s",
                time.format(dtf),
                transactionID,
                type,
                amount,
                status,
                description
                );
    }
}
