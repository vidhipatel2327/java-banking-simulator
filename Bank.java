import java.util.ArrayList;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Bank {

    private ArrayList<BankAccount> accounts;

    public Bank() {
        accounts = new ArrayList<>();
    }

    public boolean addAccount(BankAccount account) {

        if (
            findAccount(
                account.getAccountNumber()
            ) != null
        ) {
            return false;
        }

        accounts.add(account);
        return true;
    }

    public BankAccount findAccount(
        int accountNumber
    ) {

        for (BankAccount account : accounts) {

            if (
                account.getAccountNumber()
                == accountNumber
            ) {
                return account;
            }
        }

        return null;
    }

    public boolean transfer(
        int fromAccountNumber,
        int toAccountNumber,
        double amount
    ) {

        BankAccount fromAccount =
            findAccount(fromAccountNumber);

        BankAccount toAccount =
            findAccount(toAccountNumber);

        if (
            fromAccount == null
            || toAccount == null
        ) {
            return false;
        }

        if (
            fromAccountNumber
            == toAccountNumber
        ) {
            return false;
        }

        if (amount <= 0) {
            return false;
        }

        if (
            fromAccount.getBalance()
            < amount
        ) {
            return false;
        }

        fromAccount.subtractBalance(amount);
        toAccount.addBalance(amount);

        fromAccount.addTransaction(
            "Transfer Out",
            amount
        );

        toAccount.addTransaction(
            "Transfer In",
            amount
        );

        return true;
    }

    public ArrayList<BankAccount> getAccounts() {
        return accounts;
    }

    public void saveData(String filename) {

        try {
            FileWriter writer =
                new FileWriter(filename);

            for (BankAccount account : accounts) {

                writer.write(
                    "ACCOUNT|"
                    + account.getAccountNumber()
                    + "|"
                    + account.getAccountHolder()
                    + "|"
                    + account.getBalance()
                    + "\n"
                );

                for (
                    Transaction transaction
                    : account.getTransactions()
                ) {

                    writer.write(
                        "TRANSACTION|"
                        + transaction.getType()
                        + "|"
                        + transaction.getAmount()
                        + "|"
                        + transaction.getBalanceAfter()
                        + "\n"
                    );
                }

                writer.write("END\n\n");
            }

            writer.close();

        } catch (IOException error) {
            System.out.println(
                "Could not save bank data."
            );
        }
    }

    public void loadData(String filename) {

        File file = new File(filename);

        if (!file.exists()) {
            return;
        }

        try {
            Scanner fileScanner =
                new Scanner(file);

            BankAccount currentAccount = null;

            while (fileScanner.hasNextLine()) {

                String line =
                    fileScanner.nextLine();

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts =
                    line.split("\\|", -1);

                if (
                    parts[0].equals("ACCOUNT")
                    && parts.length == 4
                ) {

                    int accountNumber =
                        Integer.parseInt(parts[1]);

                    String accountHolder =
                        parts[2];

                    double balance =
                        Double.parseDouble(
                            parts[3]
                        );

                    currentAccount =
                        new BankAccount(
                            accountHolder,
                            accountNumber
                        );

                    currentAccount.setBalance(
                        balance
                    );

                    addAccount(currentAccount);

                } else if (
                    parts[0].equals("TRANSACTION")
                    && parts.length == 4
                    && currentAccount != null
                ) {

                    String type = parts[1];

                    double amount =
                        Double.parseDouble(
                            parts[2]
                        );

                    double balanceAfter =
                        Double.parseDouble(
                            parts[3]
                        );

                    currentAccount.addSavedTransaction(
                        type,
                        amount,
                        balanceAfter
                    );

                } else if (
                    parts[0].equals("END")
                ) {
                    currentAccount = null;
                }
            }

            fileScanner.close();

        } catch (
            IOException
            | NumberFormatException error
        ) {

            System.out.println(
                "Could not load bank data."
            );
        }
    }
}