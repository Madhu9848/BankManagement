package bank;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * OOP model for a bank account with full transaction history.
 */
public class Account {
    private static int counter = 100000;

    private final String            accountNo;
    private final String            holderName;
    private final AccountType       type;
    private final String            createdDate;
    private       double            balance;
    private       boolean           active;
    private final ArrayList<Transaction> transactions;

    public Account(String holderName, AccountType type, double initialDeposit) {
        if (holderName == null || holderName.isBlank())
            throw new IllegalArgumentException("Account holder name cannot be empty.");
        if (initialDeposit < 0)
            throw new IllegalArgumentException("Initial deposit cannot be negative.");

        this.accountNo    = "ACC" + (++counter);
        this.holderName   = holderName.trim();
        this.type         = type;
        this.balance      = initialDeposit;
        this.active       = true;
        this.transactions = new ArrayList<>();
        this.createdDate  = java.time.LocalDate.now()
                .format(java.time.format.DateTimeFormatter.ofPattern("dd-MM-yyyy"));

        if (initialDeposit > 0)
            transactions.add(new Transaction(
                    Transaction.Type.DEPOSIT, initialDeposit, balance, "Account opening deposit"));
    }

    // ─── Operations ───────────────────────────────────────────────────────────

    public void deposit(double amount, String desc) throws BankException {
        checkActive();
        if (amount <= 0) throw new BankException("Deposit amount must be greater than 0.");
        balance += amount;
        transactions.add(new Transaction(Transaction.Type.DEPOSIT, amount, balance, desc));
    }

    public void withdraw(double amount, String desc) throws BankException {
        checkActive();
        if (amount <= 0)      throw new BankException("Withdrawal amount must be greater than 0.");
        if (amount > balance) throw new BankException(
                String.format("Insufficient funds. Available: Rs.%.2f", balance));
        balance -= amount;
        transactions.add(new Transaction(Transaction.Type.WITHDRAWAL, amount, balance, desc));
    }

    public void transferOut(double amount, String toAccount) throws BankException {
        checkActive();
        if (amount <= 0)      throw new BankException("Transfer amount must be > 0.");
        if (amount > balance) throw new BankException(
                String.format("Insufficient funds. Available: Rs.%.2f", balance));
        balance -= amount;
        transactions.add(new Transaction(
                Transaction.Type.TRANSFER_OUT, amount, balance, "Transfer to " + toAccount));
    }

    public void transferIn(double amount, String fromAccount) throws BankException {
        checkActive();
        balance += amount;
        transactions.add(new Transaction(
                Transaction.Type.TRANSFER_IN, amount, balance, "Transfer from " + fromAccount));
    }

    public void closeAccount() throws BankException {
        if (!active) throw new BankException("Account is already closed.");
        if (balance > 0) throw new BankException(
                String.format("Withdraw remaining balance of Rs.%.2f before closing.", balance));
        this.active = false;
    }

    // ─── Getters ──────────────────────────────────────────────────────────────

    public String              getAccountNo()    { return accountNo; }
    public String              getHolderName()   { return holderName; }
    public AccountType         getType()         { return type; }
    public double              getBalance()      { return balance; }
    public boolean             isActive()        { return active; }
    public String              getCreatedDate()  { return createdDate; }
    public List<Transaction>   getTransactions() { return Collections.unmodifiableList(transactions); }
    public int                 getTxCount()      { return transactions.size(); }

    private void checkActive() throws BankException {
        if (!active) throw new BankException("Account " + accountNo + " is closed.");
    }

    @Override
    public String toString() {
        return String.format("%-9s | %-20s | %-15s | Rs.%-12.2f | %s",
                accountNo, holderName, type, balance, active ? "ACTIVE" : "CLOSED");
    }
}
