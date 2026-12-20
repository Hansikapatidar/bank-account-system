package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/** Model: one entry in an account statement. */
public class Transaction {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    private final String type;
    private final double amount;
    private final double balanceAfter;
    private final LocalDateTime time;

    public Transaction(String type, double amount, double balanceAfter) {
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.time = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return String.format("%s | %-16s | Rs.%10.2f | Balance: Rs.%10.2f", time.format(FORMAT), type, amount, balanceAfter);
    }
}
