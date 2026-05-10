package service;

import model.*;

public class ReportGenerator {

    public void generateReport(Account account) {

        double totalIncome = 0;
        double totalExpense = 0;

        for (Transaction t : account.getTransactions()) {

            if (t instanceof Income) {
                totalIncome += t.getAmount();
            }
            else if (t instanceof Expense) {
                totalExpense += t.getAmount();
            }
        }

        System.out.println("\n========= FINANCIAL REPORT =========");

        System.out.println("Total Income  : Rs. " + totalIncome);
        System.out.println("Total Expense : Rs. " + totalExpense);
        System.out.println("Net Savings   : Rs. " + account.getBalance());

        System.out.println("====================================");

        System.out.println("\nTransaction History:");

        for (Transaction t : account.getTransactions()) {
            System.out.println(t);
        }
    }
}