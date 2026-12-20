package service;

import exception.AccountNotFoundException;
import exception.BankException;
import exception.InsufficientBalanceException;
import exception.InvalidAmountException;
import model.Account;
import model.CurrentAccount;
import model.InterestBearing;
import model.SavingsAccount;
import model.Transaction;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Service: bank operations on a HashMap of accounts. */
public class BankService {
    private final Map<String, Account> accounts = new HashMap<>();
    private int nextNumber = 1001;

    public Account createAccount(String type, String holderName, double openingBalance) throws BankException {
        if (holderName == null || holderName.trim().isEmpty()) {
            throw new BankException("Account holder name cannot be empty.");
        }
        if (openingBalance < 0) {
            throw new InvalidAmountException("Opening balance cannot be negative.");
        }
        String number = "ACC" + nextNumber;
        Account account;
        if (type.equalsIgnoreCase("SAVINGS")) {
            if (openingBalance < SavingsAccount.MIN_BALANCE) {
                throw new InvalidAmountException("Savings account needs a minimum opening balance of Rs."
                        + (int) SavingsAccount.MIN_BALANCE);
            }
            account = new SavingsAccount(number, holderName.trim(), openingBalance);
        } else if (type.equalsIgnoreCase("CURRENT")) {
            account = new CurrentAccount(number, holderName.trim(), openingBalance);
        } else {
            throw new BankException("Unknown account type: " + type);
        }
        nextNumber++;
        accounts.put(number, account);
        return account;
    }

    public Account getAccount(String accountNumber) throws AccountNotFoundException {
        Account account = accounts.get(accountNumber.trim().toUpperCase());
        if (account == null) {
            throw new AccountNotFoundException(accountNumber);
        }
        return account;
    }

    public void deposit(String accountNumber, double amount) throws BankException {
        getAccount(accountNumber).deposit(amount);
    }

    public void withdraw(String accountNumber, double amount) throws BankException {
        getAccount(accountNumber).withdraw(amount);
    }

    /**
     * Moves money between two accounts. The whole method is synchronized so two
     * transfers cannot interleave and leave the balances inconsistent.
     */
    public synchronized void transfer(String fromNumber, String toNumber, double amount) throws BankException {
        Account from = getAccount(fromNumber);
        Account to = getAccount(toNumber);
        if (from == to) {
            throw new BankException("Cannot transfer to the same account.");
        }
        from.withdraw(amount);   // throws if invalid or insufficient, so nothing is changed
        to.deposit(amount);
    }

    /** Adds interest to a savings account; other account types do not earn interest. */
    public double addInterest(String accountNumber) throws BankException {
        Account account = getAccount(accountNumber);
        if (account instanceof InterestBearing) {
            InterestBearing interestAccount = (InterestBearing) account;
            double interest = interestAccount.calculateInterest();
            interestAccount.addInterest();
            return interest;
        }
        throw new BankException(account.getAccountType() + " accounts do not earn interest.");
    }

    public List<Account> getAllAccounts() {
        return new ArrayList<>(accounts.values());
    }

    /** Writes the statement of one account to a text file using BufferedWriter. */
    public String exportStatement(String accountNumber) throws BankException, IOException {
        Account account = getAccount(accountNumber);
        String fileName = account.getAccountNumber() + "_statement.txt";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write("Statement for " + account);
            writer.newLine();
            for (Transaction t : account.getTransactions()) {
                writer.write(t.toString());
                writer.newLine();
            }
        }
        return fileName;
    }
}
