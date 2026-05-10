package ui;

import java.util.Scanner;

import model.*;
import service.ReportGenerator;
import util.InputValidator;

public class FinanceTrackerApp {

    public static void displayMenu() {

        System.out.println("\n========== PERSONAL FINANCE TRACER ==========");
        System.out.println("1. Add Income");
        System.out.println("2. Add Expense");
        System.out.println("3. View Report");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Account account = new Account();
        ReportGenerator reportGenerator = new ReportGenerator();

        while (true) {

            displayMenu();

            int choice;

            try {
                choice = sc.nextInt();
                sc.nextLine();
            }
            catch (Exception e) {
                System.out.println("Invalid input.");
                sc.nextLine();
                continue;
            }

            switch (choice) {

                case 1:

                    System.out.print("Enter Income Amount: ");
                    double incomeAmount = sc.nextDouble();
                    sc.nextLine();

                    if (!InputValidator.isValidAmount(incomeAmount)) {
                        System.out.println("Amount must be positive.");
                        break;
                    }

                    System.out.print("Enter Income Category: ");
                    String incomeCategory = sc.nextLine();

                    System.out.print("Enter Date: ");
                    String incomeDate = sc.nextLine();

                    Income income = new Income(
                            incomeAmount,
                            incomeCategory,
                            incomeDate
                    );

                    account.addTransaction(income);
                    break;

                case 2:

                    System.out.print("Enter Expense Amount: ");
                    double expenseAmount = sc.nextDouble();
                    sc.nextLine();

                    if (!InputValidator.isValidAmount(expenseAmount)) {
                        System.out.println("Amount must be positive.");
                        break;
                    }

                    System.out.print("Enter Expense Category: ");
                    String expenseCategory = sc.nextLine();

                    System.out.print("Enter Date: ");
                    String expenseDate = sc.nextLine();

                    Expense expense = new Expense(
                            expenseAmount,
                            expenseCategory,
                            expenseDate
                    );

                    account.addTransaction(expense);
                    break;

                case 3:

                    reportGenerator.generateReport(account);
                    break;

                case 4:

                    System.out.println("Exiting Application...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }
}