package model;

import java.util.ArrayList;

public class Account {

    private double balance;
    private ArrayList<Transaction> transactions;

    public Account() {
        balance = 0;
        transactions = new ArrayList<>();
    }

    public void addTransaction(Transaction transaction) {

        if (transaction == null) {
            System.out.println("Invalid transaction.");
            return;
        }

        transaction.apply(this);
        transactions.add(transaction);

        System.out.println("Transaction Added Successfully.");
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }
}