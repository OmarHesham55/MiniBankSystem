package com.account;

public class CurrentAccount extends Account {
    private double overdraftLimit;

    public CurrentAccount(int id, String name,double balance, double overdraftLimit)
    {
        super(id,name,balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public boolean withdraw(double amount) {
        boolean canWithdraw = getBalance() + overdraftLimit >= amount;
        if(amount < 0) {
            System.out.println("invalid amount");
            return false;
        }
        if(canWithdraw){
            setBalance(getBalance() - amount);
            System.out.println("Current account balance is " + getBalance());
            return true;
        }
        else{
            System.out.println("you can't withdraw anymore");
            return false;
        }
    }
}
