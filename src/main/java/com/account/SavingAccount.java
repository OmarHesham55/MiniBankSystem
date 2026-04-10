package com.account;

public class SavingAccount extends Account {

    private double interestRate;

    public SavingAccount(int id, String name,double balance, double interestRate) {
        super(id, name,balance);
        this.interestRate = interestRate;
    }

    @Override
    public boolean withdraw(double amount) {

        if(amount <= 0) {
//            throw new IllegalArgumentException("Amount must be greater than 0.");
        System.out.println("Amount must be greater than 0.");
        return false;
        }

        if(getBalance() < amount) {
            System.out.println("Insufficient funds");
            return false;
        }
        setBalance(getBalance() - amount);
        return true;
    }

    public void addInterest() {
        double interest = interestRate * getBalance();
        setBalance(getBalance() + interest);
    }

}
