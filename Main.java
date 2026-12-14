import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Bank bank = new Bank();

        bank.loadData("bank_data.txt");

        showMenu();

        while (true) {

            System.out.print(
                "\nChoose an option (number or command): "
            );

            String choice = scanner.nextLine()
                .trim()
                .toLowerCase()
                .replaceAll("\\s+", " ");

            if (
                choice.equals("1")
                || choice.equals("create account")
            ) {
                createAccount(scanner, bank);

            } else if (
                choice.equals("2")
                || choice.equals("view accounts")
            ) {
                viewAccounts(bank);

            } else if (
                choice.equals("3")
                || choice.equals("find account")
            ) {
                findAccount(scanner, bank);

            } else if (
                choice.equals("4")
                || choice.equals("deposit")
            ) {
                deposit(scanner, bank);

            } else if (
                choice.equals("5")
                || choice.equals("withdraw")
            ) {
                withdraw(scanner, bank);

            } else if (
                choice.equals("6")
                || choice.equals("transfer")
            ) {
                transferMoney(scanner, bank);

            } else if (
                choice.equals("7")
                || choice.equals("history")
            ) {
                viewTransactionHistory(scanner, bank);

            } else if (
                choice.equals("8")
                || choice.equals("show menu")
            ) {
                showMenu();

            } else if (
                choice.equals("0")
                || choice.equals("exit")
            ) {

                 bank.saveData("bank_data.txt");
                 
                System.out.println("Goodbye!");
                break;

            } else {
                System.out.println(
                    "Invalid option. Enter a menu number or command."
                );
            }
        }

        scanner.close();
    }


    public static void showMenu() {

        System.out.println(
            "\n================================"
        );
        System.out.println(
            "        BANKING SYSTEM"
        );
        System.out.println(
            "================================"
        );

        System.out.println(
            "1 - Create Account        [create account]"
        );
        System.out.println(
            "2 - View All Accounts     [view accounts]"
        );
        System.out.println(
            "3 - Find Account          [find account]"
        );
        System.out.println(
            "4 - Deposit               [deposit]"
        );
        System.out.println(
            "5 - Withdraw              [withdraw]"
        );
        System.out.println(
            "6 - Transfer              [transfer]"
        );
        System.out.println(
            "7 - Transaction History   [history]"
        );
        System.out.println(
            "8 - Show Menu             [show menu]"
        );
        System.out.println(
            "0 - Exit                  [exit]"
        );
    }


    public static int getIntegerInput(
        Scanner scanner,
        String message
    ) {

        while (true) {

            System.out.print(message);

            String input =
                scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);

            } catch (NumberFormatException error) {
                System.out.println(
                    "Please enter a valid whole number."
                );
            }
        }
    }


    public static double getDoubleInput(
        Scanner scanner,
        String message
    ) {

        while (true) {

            System.out.print(message);

            String input =
                scanner.nextLine().trim();

            try {
                return Double.parseDouble(input);

            } catch (NumberFormatException error) {
                System.out.println(
                    "Please enter a valid amount."
                );
            }
        }
    }


    public static boolean getConfirmation(
        Scanner scanner,
        String message
    ) {

        while (true) {

            System.out.print(message);

            String answer =
                scanner.nextLine()
                    .trim()
                    .toLowerCase();

            if (answer.equals("yes")) {
                return true;

            } else if (answer.equals("no")) {
                return false;

            } else {
                System.out.println(
                    "Please enter yes or no."
                );
            }
        }
    }


    public static void createAccount(
        Scanner scanner,
        Bank bank
    ) {

        String name;

        while (true) {

            System.out.print(
                "\nEnter account holder name: "
            );

            name = scanner.nextLine().trim();

            if (!name.isEmpty()) {
                break;
            }

            System.out.println(
                "Account holder name cannot be empty."
            );
        }

        int accountNumber = getIntegerInput(
            scanner,
            "Enter account number: "
        );

        BankAccount account =
            new BankAccount(
                name,
                accountNumber
            );

        boolean added =
            bank.addAccount(account);

        if (added) {

            bank.saveData("bank_data.txt");

            System.out.println(
                "Account created successfully."
            );

        } else {
            System.out.println(
                "An account with that number already exists."
            );
        }
    }


    public static void viewAccounts(
        Bank bank
    ) {

        if (bank.getAccounts().isEmpty()) {
            System.out.println(
                "\nNo accounts have been created yet."
            );
            return;
        }

        System.out.println(
            "\n================================"
        );
        System.out.println(
            "          ALL ACCOUNTS"
        );
        System.out.println(
            "================================"
        );

        for (
            BankAccount account
            : bank.getAccounts()
        ) {

            System.out.printf(
                "%d - %s - $%,.2f%n",
                account.getAccountNumber(),
                account.getAccountHolder(),
                account.getBalance()
            );
        }
    }


    public static void findAccount(
        Scanner scanner,
        Bank bank
    ) {

        if (bank.getAccounts().isEmpty()) {
            System.out.println(
                "\nNo accounts have been created yet."
            );
            return;
        }

        int accountNumber = getIntegerInput(
            scanner,
            "\nEnter account number: "
        );

        BankAccount account =
            bank.findAccount(accountNumber);

        if (account == null) {
            System.out.println(
                "Account not found."
            );
            return;
        }

        System.out.println(
            "\n================================"
        );
        System.out.println(
            "         ACCOUNT FOUND"
        );
        System.out.println(
            "================================"
        );

        System.out.println(
            "Account Holder: "
            + account.getAccountHolder()
        );

        System.out.println(
            "Account Number: "
            + account.getAccountNumber()
        );

        System.out.printf(
            "Balance: $%,.2f%n",
            account.getBalance()
        );
    }


    public static void deposit(
        Scanner scanner,
        Bank bank
    ) {

        if (bank.getAccounts().isEmpty()) {
            System.out.println(
                "\nNo accounts have been created yet."
            );
            return;
        }

        int accountNumber = getIntegerInput(
            scanner,
            "\nEnter account number: "
        );

        BankAccount account =
            bank.findAccount(accountNumber);

        if (account == null) {
            System.out.println(
                "Account not found."
            );
            return;
        }

        double amount = getDoubleInput(
            scanner,
            "Enter deposit amount: $"
        );

        boolean deposited =
            account.deposit(amount);

        if (deposited) {

            bank.saveData("bank_data.txt");

            System.out.printf(
                "Deposit successful. New balance: $%,.2f%n",
                account.getBalance()
            );

        } else {
            System.out.println(
                "Deposit amount must be greater than $0."
            );
        }
    }


    public static void withdraw(
        Scanner scanner,
        Bank bank
    ) {

        if (bank.getAccounts().isEmpty()) {
            System.out.println(
                "\nNo accounts have been created yet."
            );
            return;
        }

        int accountNumber = getIntegerInput(
            scanner,
            "\nEnter account number: "
        );

        BankAccount account =
            bank.findAccount(accountNumber);

        if (account == null) {
            System.out.println(
                "Account not found."
            );
            return;
        }

        double amount = getDoubleInput(
            scanner,
            "Enter withdrawal amount: $"
        );

        if (amount <= 0) {
            System.out.println(
                "Withdrawal amount must be greater than $0."
            );
            return;
        }

        if (amount > account.getBalance()) {

            System.out.printf(
                "Insufficient funds. Current balance: $%,.2f%n",
                account.getBalance()
            );

            return;
        }

        double balanceAfter =
            account.getBalance() - amount;

        System.out.println(
            "\n================================"
        );
        System.out.println(
            "       WITHDRAWAL DETAILS"
        );
        System.out.println(
            "================================"
        );

        System.out.println(
            "Account: "
            + account.getAccountHolder()
            + " ("
            + account.getAccountNumber()
            + ")"
        );

        System.out.printf(
            "Amount:          $%,.2f%n",
            amount
        );

        System.out.printf(
            "Current Balance: $%,.2f%n",
            account.getBalance()
        );

        System.out.printf(
            "Balance After:   $%,.2f%n",
            balanceAfter
        );

        boolean confirm = getConfirmation(
            scanner,
            "\nConfirm withdrawal? (yes/no): "
        );

        if (!confirm) {
            System.out.println(
                "Withdrawal cancelled."
            );
            return;
        }

        account.withdraw(amount);

        bank.saveData("bank_data.txt");

        System.out.printf(
            "Withdrawal successful. New balance: $%,.2f%n",
            account.getBalance()
        );
    }


    public static void transferMoney(
        Scanner scanner,
        Bank bank
    ) {

        if (bank.getAccounts().size() < 2) {
            System.out.println(
                "\nAt least two accounts are needed to make a transfer."
            );
            return;
        }

        int fromAccountNumber = getIntegerInput(
            scanner,
            "\nEnter the account number to transfer from: "
        );

        BankAccount fromAccount =
            bank.findAccount(fromAccountNumber);

        if (fromAccount == null) {
            System.out.println(
                "Source account not found."
            );
            return;
        }

        int toAccountNumber = getIntegerInput(
            scanner,
            "Enter the account number to transfer to: "
        );

        BankAccount toAccount =
            bank.findAccount(toAccountNumber);

        if (toAccount == null) {
            System.out.println(
                "Destination account not found."
            );
            return;
        }

        if (fromAccountNumber == toAccountNumber) {
            System.out.println(
                "You cannot transfer money to the same account."
            );
            return;
        }

        double amount = getDoubleInput(
            scanner,
            "Enter transfer amount: $"
        );

        if (amount <= 0) {
            System.out.println(
                "Transfer amount must be greater than $0."
            );
            return;
        }

        if (amount > fromAccount.getBalance()) {

            System.out.printf(
                "Insufficient funds. Current balance: $%,.2f%n",
                fromAccount.getBalance()
            );

            return;
        }

        double balanceAfter =
            fromAccount.getBalance() - amount;

        System.out.println(
            "\n================================"
        );
        System.out.println(
            "        TRANSFER DETAILS"
        );
        System.out.println(
            "================================"
        );

        System.out.println(
            "From: "
            + fromAccount.getAccountHolder()
            + " ("
            + fromAccount.getAccountNumber()
            + ")"
        );

        System.out.println(
            "To:   "
            + toAccount.getAccountHolder()
            + " ("
            + toAccount.getAccountNumber()
            + ")"
        );

        System.out.printf(
            "Amount:          $%,.2f%n",
            amount
        );

        System.out.printf(
            "Current Balance: $%,.2f%n",
            fromAccount.getBalance()
        );

        System.out.printf(
            "Balance After:   $%,.2f%n",
            balanceAfter
        );

        boolean confirm = getConfirmation(
            scanner,
            "\nConfirm transfer? (yes/no): "
        );

        if (!confirm) {
            System.out.println(
                "Transfer cancelled."
            );
            return;
        }

        boolean transferred =
            bank.transfer(
                fromAccountNumber,
                toAccountNumber,
                amount
            );

        if (transferred) {

            bank.saveData("bank_data.txt");

            System.out.printf(
                "Transfer successful. New balance: $%,.2f%n",
                fromAccount.getBalance()
            );

        } else {
            System.out.println(
                "Transfer failed."
            );
        }
    }


    public static void viewTransactionHistory(
        Scanner scanner,
        Bank bank
    ) {

        if (bank.getAccounts().isEmpty()) {
            System.out.println(
                "\nNo accounts have been created yet."
            );
            return;
        }

        int accountNumber = getIntegerInput(
            scanner,
            "\nEnter account number: "
        );

        BankAccount account =
            bank.findAccount(accountNumber);

        if (account == null) {
            System.out.println(
                "Account not found."
            );
            return;
        }

        System.out.println(
            "\n================================"
        );
        System.out.println(
            "      TRANSACTION HISTORY"
        );
        System.out.println(
            "================================"
        );

        System.out.println(
            "Account: "
            + account.getAccountHolder()
            + " ("
            + account.getAccountNumber()
            + ")"
        );

        System.out.printf(
            "Current Balance: $%,.2f%n",
            account.getBalance()
        );

        if (account.getTransactions().isEmpty()) {
            System.out.println(
                "\nNo transactions have been made yet."
            );
            return;
        }

        System.out.println(
            "\n--------------------------------"
        );

        for (
            Transaction transaction
            : account.getTransactions()
        ) {

            System.out.println(
                transaction.getType()
            );

            System.out.printf(
                "Amount:        $%,.2f%n",
                transaction.getAmount()
            );

            System.out.printf(
                "Balance After: $%,.2f%n",
                transaction.getBalanceAfter()
            );

            System.out.println();
        }

        System.out.println(
            "--------------------------------"
        );
    }
}