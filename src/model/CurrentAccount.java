package model;

/** Current account: no minimum balance, but allows an overdraft up to a limit. */
public class CurrentAccount extends Account {
    public static final double OVERDRAFT_LIMIT = 10000;

    public CurrentAccount(String accountNumber, String holderName, double openingBalance) {
        super(accountNumber, holderName, openingBalance);
    }

    @Override
    public String getAccountType() { return "CURRENT"; }

    @Override
    protected double getMinimumAllowedBalance() { return -OVERDRAFT_LIMIT; }
}
