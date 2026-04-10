package com.client;

import com.account.Account;
import com.transaction.Transaction;

import java.util.ArrayList;
import java.util.List;

public class Bank {
    private List<Account> accounts = new ArrayList<Account>();
    private List<Transaction> transactions = new ArrayList<>();;

     public void addAccount(Account account){
         accounts.add(account);
     }

     public Account findAccountById(int id){
         return accounts.stream()
                 .filter(acc -> acc.getId() == id)
                 .findFirst()
                 .orElse(null);
     }

     public Account findAccountByName(String name){
         return accounts.stream()
                 .filter(account -> account.getName().equals(name))
                 .findFirst()
                 .orElse(null);
     }

     public void getBalance(int id){
         Account account = findAccountById(id);
         if (account == null)
         {
             System.out.println("Account with id " + id + " not found");
             return;
         }
         double balance = accounts.stream()
                 .filter(acc -> acc.getId() == id)
                 .findFirst()
                 .map(Account::getBalance)
                 .get();
         System.out.println("Current account balance is " + balance);
     }

     public void transferMoney(int fromId, int toId, double amount){
         Account fromAccount = findAccountById(fromId);
         Account toAccount = findAccountById(toId);

         if (amount <= 0 ) {
             System.out.println("Invalid amount");
             return;
         }

         if(fromAccount == null || toAccount == null) {
             System.out.println("invalid accounts");
             return;
         }


         boolean transferSuccessful = fromAccount.withdraw(amount);

         if(transferSuccessful) {
             toAccount.deposit(amount);
             addTransaction(fromId,toId,amount);
             System.out.println("Transfer Successful");
             System.out.println("Transferred " + amount + " from "
                     + fromAccount.getName() + " to " + toAccount.getName());
         }
         else {
             System.out.println("failed to transfer");
         }
     }

    public List<Transaction> getTransactions() {
        return transactions;
    }

     private void addTransaction(int fromId, int toId, double amount){
         transactions.add(new Transaction(fromId,toId,amount));
     }
}
