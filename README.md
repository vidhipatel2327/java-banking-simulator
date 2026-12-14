# Java Banking Simulator

A command-line banking simulator built with Java that allows users to create and manage bank accounts, make deposits and withdrawals, transfer money between accounts, and view transaction history.

I built this project to practice object-oriented programming in Java while focusing on multiple interacting classes, input validation, transaction management, file storage, and creating a user-friendly command-line application.

## Features

- Create and manage multiple bank accounts
- Prevent duplicate account numbers
- Find accounts by account number
- View all accounts and current balances
- Deposit money into accounts
- Withdraw money with insufficient-funds protection
- Confirm withdrawals before they are completed
- Transfer money between accounts
- Confirm transfer details before completing a transfer
- Prevent transfers to the same account
- Prevent invalid or negative transaction amounts
- Track deposits, withdrawals, incoming transfers, and outgoing transfers
- View detailed transaction history
- Display balances and transaction amounts with formatted currency
- Save accounts, balances, and transaction history between sessions
- Automatically load saved banking data when the program starts
- Use either menu numbers or text commands
- Handle extra spaces and capitalization in commands
- Handle invalid user input without crashing

## Technologies Used

- Java
- Object-Oriented Programming
- ArrayList
- Java File I/O
- Scanner
- Exception Handling
- Command-Line Interface (CLI)

## Project Structure

The project uses multiple Java classes to separate responsibilities.

- `Main.java` handles the command-line interface, user input, validation, and menu options.
- `Bank.java` manages bank accounts, transfers, and saving and loading data.
- `BankAccount.java` represents an individual bank account and manages balances and transactions.
- `Transaction.java` represents an individual transaction and stores its type, amount, and resulting balance.

## How to Run

### 1. Make Sure Java Is Installed

This project requires Java.

Open Terminal on macOS/Linux or Command Prompt/PowerShell on Windows and enter:

    java --version

Then check that the Java compiler is installed:

    javac --version

If both commands display a Java version, you are ready to continue.

### 2. Make Sure Git Is Installed

To download the project using Git, enter:

    git --version

If Git displays a version number, continue to the next step.

If Git is not installed, you can also download the repository as a ZIP file from GitHub and extract it on your computer.

### 3. Clone the Repository

Open Terminal or Command Prompt and run:

    git clone https://github.com/vidhipatel2327/java-banking-simulator.git

This downloads the project to your computer.

### 4. Open the Project Folder

Move into the downloaded project folder:

    cd java-banking-simulator

### 5. Compile the Java Files

Compile all of the Java source files:

    javac Main.java BankAccount.java Transaction.java Bank.java

If the command completes without displaying an error, the program compiled successfully.

### 6. Run the Program

Start the Banking Simulator:

    java Main

The main menu should appear:

    ================================
            BANKING SYSTEM
    ================================

    1 - Create Account        [create account]
    2 - View All Accounts     [view accounts]
    3 - Find Account          [find account]
    4 - Deposit               [deposit]
    5 - Withdraw              [withdraw]
    6 - Transfer              [transfer]
    7 - Transaction History   [history]
    8 - Show Menu             [show menu]
    0 - Exit                  [exit]

You can select an option using either its number or its command.

For example, to create an account you can enter:

    1

or:

    create account

To make a deposit, you can enter:

    4

or:

    deposit

Commands are not case-sensitive, and extra spaces are handled automatically.

For example:

    DEPOSIT

and:

    deposit

will both work.

## Example Usage

After creating an account, you can deposit money into it:

    Enter account number: 1001
    Enter deposit amount: $25000

The program will display:

    Deposit successful. New balance: $25,000.00

When making a withdrawal, the program displays the transaction details before completing it:

    ================================
           WITHDRAWAL DETAILS
    ================================

    Account: Alex Smith (1001)
    Amount:          $5,000.00
    Current Balance: $25,000.00
    Balance After:   $20,000.00

    Confirm withdrawal? (yes/no):

Transfers also display the source account, destination account, amount, and resulting balance before asking for confirmation.

## Transaction History

Each account keeps a transaction history that can include:

- Deposits
- Withdrawals
- Transfer In transactions
- Transfer Out transactions

The history also records the account balance after each transaction.

## Saved Data

The program automatically saves account information, balances, and transaction history locally in a `bank_data.txt` file.

Data is saved after account creation and successful transactions. It is automatically loaded again the next time the program starts.

The `bank_data.txt` file is not included in this GitHub repository. Each person who downloads and runs the project starts with their own empty banking simulator and creates their own local data file.

## Important Note

This project is a programming simulation created for educational purposes.

It does not connect to real banks, process real payments, or use real financial accounts.