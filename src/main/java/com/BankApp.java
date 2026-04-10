package com;

import com.account.Account;
import com.account.SavingAccount;
import com.client.Bank;
import com.transaction.Transaction;

import java.util.List;
import java.util.Scanner;

public class BankApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();
        while(true) {
            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Show Transactions");
            System.out.println("6. Show Balance");
            System.out.println("7. Exit");
            System.out.print("Choose option: ");

            int option = sc.nextInt();

            switch (option) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Balance: ");
                    double balance = sc.nextDouble();

                    System.out.print("Enter Interest Rate: ");
                    double rate = sc.nextDouble();

                    bank.addAccount(new SavingAccount(id, name, balance, rate));

                    System.out.println("Account Created Successfully!");
                    break;
                // DEPOSIT
                case 2:
                    System.out.print("Enter Account ID: ");
                    int depId = sc.nextInt();

                    System.out.print("Enter Amount: ");
                    double depAmount = sc.nextDouble();

                    Account depAcc = bank.findAccountById(depId);

                    if (depAcc != null) {
                        depAcc.deposit(depAmount);
                        System.out.println("Deposit Successful. New Balance: " + depAcc.getBalance());
                    } else {
                        System.out.println("Account not found");
                    }
                    break;

                // WITHDRAW
                case 3:
                    System.out.print("Enter Account ID: ");
                    int wId = sc.nextInt();

                    System.out.print("Enter Amount: ");
                    double wAmount = sc.nextDouble();

                    Account wAcc = bank.findAccountById(wId);

                    if (wAcc != null) {
                        boolean success = wAcc.withdraw(wAmount);

                        if (success)
                            System.out.println("Withdraw Successful. Balance: " + wAcc.getBalance());
                        else
                            System.out.println("Withdraw Failed");
                    } else {
                        System.out.println("Account not found");
                    }
                    break;

                // TRANSFER
                case 4:
                    System.out.print("From ID: ");
                    int fromId = sc.nextInt();

                    System.out.print("To ID: ");
                    int toId = sc.nextInt();

                    System.out.print("Amount: ");
                    double amount = sc.nextDouble();

                    bank.transferMoney(fromId, toId, amount);
                    break;

                // SHOW TRANSACTIONS
                case 5:
                    List<Transaction> transactions = bank.getTransactions();

                    if (transactions == null || transactions.isEmpty()) {
                        System.out.println("No transactions yet");
                    } else {
                        for (Transaction t : transactions) {
                            System.out.println(
                                    "From: " + t.getFromAccountId() +
                                            " To: " + t.getToAccountId() +
                                            " Amount: " + t.getAmount() +
                                            " Date: " + t.getDate()
                            );
                        }
                    }
                    break;

                case 6:
                    System.out.print("Enter Account ID: ");
                    int bId = sc.nextInt();
                    bank.getBalance(bId);
                    break;

                case 7:
                    System.out.println("Exiting system...");
                    return;

                default:
                    System.out.println("Invalid option");

            }
        }
    }

}
