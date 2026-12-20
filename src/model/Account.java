package model;

import exception.InsufficientBalanceException;
import exception.InvalidAmountException;

import java.util.ArrayList;
import java.util.List;

/**
 * Abstract base class (abstraction + encapsulation).
 * Subclasses decide their own withdrawal rule (polymorphism).
 */
public abstract class Account {
    private final String accountNumber;
    private final String holderName;
    private double balance;
    private final List<Transaction> transactions = new ArrayList<>();

    protected Account(String accountNumber, String holderName, double openingBalance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = openingBalance;
        transactions.add(new Transaction("ACCOUNT OPENED", openingBalance, balance));
    }

    public String getAccountNumber() { return accountNumber; }
    public String getHolderName() { return holderName; }
    public double getBalance() { return balance; }
    public List<Transaction> getTransactions() { return new ArrayList<>(transactions); }

    /** Each account type has its own name and withdrawal rule. */
    public abstract String getAccountType();

    protected abstract double getMinimumAllowedBalance();

    public synchronized void deposit(double amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Deposit amount must be greater than 0.");
        }
        balance += amount;
        record("DEPOSIT", amount);
    }

    public synchronized void withdraw(double amount) throws InvalidAmountException, InsufficientBalanceException {
        if (amount <= 0) {
            throw new InvalidAmountException("Withdrawal amount must be greater than 0.");
        }
        if (balance - amount < getMinimumAllowedBalance()) {
            throw new InsufficientBalanceException("Insufficient balance. Available to withdraw: Rs."
                    + String.format("%.2f", balance - getMinimumAllowedBalance()));
        }
        balance -= amount;
        record("WITHDRAWAL", amount);
    }

    protected void record(String type, double amount) {
        transactions.add(new Transaction(type, amount, balance));
    }

    protected void addToBalance(double amount) {
        balance += amount;
    }

    @Override
    public String toString() {
        return String.format("%s | %-8s | %-10s | Balance: Rs.%.2f", accountNumber, getAccountType(), holderName, balance);
    }
}
