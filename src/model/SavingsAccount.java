package model;

/** Savings account: must keep a minimum balance and earns interest. */
public class SavingsAccount extends Account implements InterestBearing {
    public static final double MIN_BALANCE = 500;
    public static final double INTEREST_RATE_PERCENT = 4.0;

    public SavingsAccount(String accountNumber, String holderName, double openingBalance) {
        super(accountNumber, holderName, openingBalance);
    }

    @Override
    public String getAccountType() { return "SAVINGS"; }

    @Override
    protected double getMinimumAllowedBalance() { return MIN_BALANCE; }

    @Override
    public double calculateInterest() {
        return getBalance() * INTEREST_RATE_PERCENT / 100;
    }

    @Override
    public synchronized void addInterest() {
        double interest = calculateInterest();
        addToBalance(interest);
        record("INTEREST", interest);
    }
}
