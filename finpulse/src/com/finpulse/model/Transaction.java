package com.finpulse.model;

public class Transaction {
    private long transactionId;
    private int fromAccount;
    private int toAccount;
    private double amount;
    private long timestamp; // Represents time index or epoch milliseconds
    private String description;

    public Transaction(long transactionId, int fromAccount, int toAccount, double amount, long timestamp, String description) {
        this.transactionId = transactionId;
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.amount = amount;
        this.timestamp = timestamp;
        this.description = description;
    }

    public long getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(long transactionId) {
        this.transactionId = transactionId;
    }

    public int getFromAccount() {
        return fromAccount;
    }

    public void setFromAccount(int fromAccount) {
        this.fromAccount = fromAccount;
    }

    public int getToAccount() {
        return toAccount;
    }

    public void setToAccount(int toAccount) {
        this.toAccount = toAccount;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return String.format("Transaction[ID: %d, From: %d, To: %d, Amt: $%.2f, Time: %d, Desc: '%s']",
                transactionId, fromAccount, toAccount, amount, timestamp, description);
    }
}
