# Bank Account System

A console-based Java application that simulates basic banking: create Savings and Current accounts, deposit, withdraw, transfer money, add interest and export account statements.

## Features
- Two account types with different rules:
  - **Savings**: minimum balance Rs. 500, earns 4% interest
  - **Current**: no minimum balance, overdraft up to Rs. 10,000
- Deposit, withdraw, transfer between accounts, balance check, mini statement
- Statement export to a text file (`BufferedWriter`)
- Custom exceptions: insufficient balance, invalid amount, account not found
- `synchronized` methods so balances stay consistent

## OOP Concepts Used
Abstraction (`Account` abstract class), Inheritance (`SavingsAccount`, `CurrentAccount`), Polymorphism (each account type has its own withdrawal rule), Interface (`InterestBearing`), Encapsulation (private fields + getters)

## Project Structure
```
src/
 ├── Main.java
 ├── model/        Account (abstract), SavingsAccount, CurrentAccount,
 │                 InterestBearing (interface), Transaction
 ├── service/      BankService.java
 └── exception/    BankException (base), InsufficientBalanceException,
                   InvalidAmountException, AccountNotFoundException
```

## How to Run (JDK 11+)
```bash
javac -d out $(find src -name "*.java")
cd out
java Main
```
Windows PowerShell: `javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName`

## Note
Accounts are kept in memory (a `HashMap`) while the program runs. Database storage is a planned improvement.

## Author
Hansika Patidar
