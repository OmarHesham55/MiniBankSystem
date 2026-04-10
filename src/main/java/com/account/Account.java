package com.account;

public abstract class Account {
    private int id;
    private String name;
    private double balance;

    public Account(int id,String name ,double balance) {
        this.id = id;
        this.name = name;
        this.balance = balance;
    }


    public void deposit(double amount) {
        if( amount <= 0 ) {
            throw new IllegalArgumentException("amount cannot be negative or zero");
        }
        this.balance += amount;
    }
    public abstract boolean withdraw(double amount);

    public int getId() {
        return id;
    }
    public double getBalance() {
        return balance;
    }
    public String getName(){
        return name;
    }
    protected void setBalance(double balance) {
        this.balance = balance;
    }
}
