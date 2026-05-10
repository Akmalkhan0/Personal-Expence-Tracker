package model;

public class Expense extends Transaction {

    public Expense(double amount, String category, String date) {
        super(amount, category, date);
    }

    @Override
    public void apply(Account account) {
        account.setBalance(account.getBalance() - amount);
    }

    @Override
    public String toString() {
        return "[EXPENSE] " + super.toString();
    }
}