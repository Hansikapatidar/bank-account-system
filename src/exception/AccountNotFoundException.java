package exception;

public class AccountNotFoundException extends BankException {
    public AccountNotFoundException(String accountNumber) {
        super("No account found with number " + accountNumber);
    }
}
