package com.finpulse.model;

public class Account {
    private int accountNumber;
    private String ownerName;
    private double balance;
    private double creditScore;
    private double totalTransactionValue;

    public Account(int accountNumber, String ownerName, double balance, double creditScore) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
        this.creditScore = creditScore;
        this.totalTransactionValue = 0.0;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double getCreditScore() {
        return creditScore;
    }

    public void setCreditScore(double creditScore) {
        this.creditScore = creditScore;
    }

    public double getTotalTransactionValue() {
        return totalTransactionValue;
    }

    public void setTotalTransactionValue(double totalTransactionValue) {
        this.totalTransactionValue = totalTransactionValue;
    }

    public void addTransactionValue(double amount) {
        this.totalTransactionValue += amount;
    }

    @Override
    public String toString() {
        return String.format("Account[No: %d, Owner: %s, Bal: $%.2f, Credit: %.1f, TxVal: $%.2f]",
                accountNumber, ownerName, balance, creditScore, totalTransactionValue);
    }
}
