package bank;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Represents a single transaction on an account.
 */
public class Transaction {
    public enum Type { DEPOSIT, WITHDRAWAL, TRANSFER_IN, TRANSFER_OUT }

    private final Type   type;
    private final double amount;
    private final double balanceAfter;
    private final String timestamp;
    private final String description;

    public Transaction(Type type, double amount, double balanceAfter, String description) {
        this.type         = type;
        this.amount       = amount;
        this.balanceAfter = balanceAfter;
        this.description  = description;
        this.timestamp    = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
    }

    @Override
    public String toString() {
        String sign = (type == Type.DEPOSIT || type == Type.TRANSFER_IN) ? "+" : "-";
        return String.format("  %s  %-14s  %s Rs.%-10.2f  Balance: Rs.%.2f  [%s]",
                timestamp, type, sign, amount, balanceAfter, description);
    }

    public Type   getType()         { return type; }
    public double getAmount()       { return amount; }
    public double getBalanceAfter() { return balanceAfter; }
    public String getTimestamp()    { return timestamp; }
    public String getDescription()  { return description; }
}
