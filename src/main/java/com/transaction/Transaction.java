package com.transaction;

import java.util.Date;

public class Transaction {
    private final int fromAccountId;
    private final int toAccountId;
    private final double amount;
    private final Date date;

    public Transaction(int fromAccountId, int toAccountId, double amount) {
        this.fromAccountId = fromAccountId;
        this.toAccountId = toAccountId;
        this.amount = amount;
        this.date = new Date();
    }
    public int getFromAccountId() {
        return fromAccountId;
    }
    public int getToAccountId() {
        return toAccountId;
    }
    public double getAmount() {
        return amount;
    }
    public Date getDate() {
        return date;
    }

}
