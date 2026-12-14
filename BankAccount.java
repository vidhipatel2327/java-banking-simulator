import java.util.ArrayList;

public class BankAccount {

    private String accountHolder;
    private int accountNumber;
    private double balance;
    private ArrayList<Transaction> transactions;

    public BankAccount(
        String accountHolder,
        int accountNumber
    ) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = 0.0;
        this.transactions = new ArrayList<>();
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public boolean deposit(double amount) {

        if (amount <= 0) {
            return false;
        }

        balance += amount;

        transactions.add(
            new Transaction(
                "Deposit",
                amount,
                balance
            )
        );

        return true;
    }

    public boolean withdraw(double amount) {

        if (amount <= 0) {
            return false;
        }

        if (amount > balance) {
            return false;
        }

        balance -= amount;

        transactions.add(
            new Transaction(
                "Withdrawal",
                amount,
                balance
            )
        );

        return true;
    }

    public void subtractBalance(double amount) {
        balance -= amount;
    }

    public void addBalance(double amount) {
        balance += amount;
    }

    public void addTransaction(
        String type,
        double amount
    ) {

        transactions.add(
            new Transaction(
                type,
                amount,
                balance
            )
        );
    }

    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void addSavedTransaction(
        String type,
        double amount,
        double balanceAfter
    ) {

        transactions.add(
            new Transaction(
                type,
                amount,
                balanceAfter
            )
        );
    }
}