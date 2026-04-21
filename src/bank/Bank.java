package bank;

import java.io.*;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Core bank system using HashMap<AccountNo, Account>.
 * Handles all account operations and file I/O.
 */
public class Bank {

    private final HashMap<String, Account> accounts;  // accountNo → Account
    private final String                   dataFile;
    private       String                   bankName;

    public Bank(String bankName, String dataFile) {
        this.accounts = new HashMap<>();
        this.bankName = bankName;
        this.dataFile = dataFile;
    }

    // ─── Account Management ───────────────────────────────────────────────────

    public Account createAccount(String holderName, AccountType type, double initialDeposit)
            throws BankException {
        if (initialDeposit < 500)
            throw new BankException("Minimum initial deposit is Rs.500.");
        Account acc = new Account(holderName, type, initialDeposit);
        accounts.put(acc.getAccountNo(), acc);
        System.out.printf("✔  Account created! No: %s | Holder: %s | Balance: Rs.%.2f%n",
                acc.getAccountNo(), acc.getHolderName(), acc.getBalance());
        return acc;
    }

    public void closeAccount(String accountNo) throws BankException {
        Account acc = getAccount(accountNo);
        acc.closeAccount();
        System.out.println("✔  Account closed: " + accountNo);
    }

    // ─── Transactions ─────────────────────────────────────────────────────────

    public void deposit(String accountNo, double amount) throws BankException {
        Account acc = getAccount(accountNo);
        acc.deposit(amount, "Cash deposit");
        System.out.printf("✔  Deposited Rs.%.2f | New Balance: Rs.%.2f%n",
                amount, acc.getBalance());
    }

    public void withdraw(String accountNo, double amount) throws BankException {
        Account acc = getAccount(accountNo);
        acc.withdraw(amount, "Cash withdrawal");
        System.out.printf("✔  Withdrawn Rs.%.2f | New Balance: Rs.%.2f%n",
                amount, acc.getBalance());
    }

    public void transfer(String fromNo, String toNo, double amount) throws BankException {
        Account from = getAccount(fromNo);
        Account to   = getAccount(toNo);
        from.transferOut(amount, toNo);
        to.transferIn(amount, fromNo);
        System.out.printf("✔  Transferred Rs.%.2f from %s to %s%n", amount, fromNo, toNo);
    }

    // ─── Display ──────────────────────────────────────────────────────────────

    public void displayAllAccounts() {
        System.out.println("\n╔══════════════════════════════════════════════════════════════════╗");
        System.out.printf( "║              🏦  %s — ALL ACCOUNTS%n", bankName);
        System.out.println("╚══════════════════════════════════════════════════════════════════╝");
        if (accounts.isEmpty()) { System.out.println("  No accounts found.\n"); return; }

        System.out.printf("  %-9s | %-20s | %-15s | %-14s | %s%n",
                "Acct No", "Holder Name", "Type", "Balance", "Status");
        System.out.println("  " + "─".repeat(75));
        accounts.values().stream()
                .sorted((a, b) -> a.getAccountNo().compareTo(b.getAccountNo()))
                .forEach(a -> System.out.println("  " + a));
        System.out.println();
    }

    public void displayAccountDetails(String accountNo) throws BankException {
        Account a = getAccount(accountNo);
        System.out.println("\n╔══════════════════════════════════════════════╗");
        System.out.println("║           📋 ACCOUNT DETAILS                 ║");
        System.out.println("╚══════════════════════════════════════════════╝");
        System.out.printf("  Account No    : %s%n",       a.getAccountNo());
        System.out.printf("  Holder Name   : %s%n",       a.getHolderName());
        System.out.printf("  Account Type  : %s%n",       a.getType());
        System.out.printf("  Created Date  : %s%n",       a.getCreatedDate());
        System.out.printf("  Status        : %s%n",       a.isActive() ? "ACTIVE" : "CLOSED");
        System.out.printf("  Balance       : Rs.%.2f%n",  a.getBalance());
        System.out.printf("  Transactions  : %d%n%n",     a.getTxCount());
    }

    public void displayBalance(String accountNo) throws BankException {
        Account a = getAccount(accountNo);
        System.out.printf("%n  Account: %s | Holder: %s | Balance: Rs.%.2f%n%n",
                a.getAccountNo(), a.getHolderName(), a.getBalance());
    }

    public void displayTransactionHistory(String accountNo) throws BankException {
        Account a = getAccount(accountNo);
        System.out.printf("%n  ── Transaction History: %s (%s) ──%n",
                a.getAccountNo(), a.getHolderName());
        System.out.println("  " + "─".repeat(80));
        List<Transaction> txns = a.getTransactions();
        if (txns.isEmpty()) {
            System.out.println("  No transactions yet.");
        } else {
            txns.forEach(System.out::println);
        }
        System.out.printf("%n  Total Transactions: %d%n%n", txns.size());
    }

    public void displaySummary() {
        long active  = accounts.values().stream().filter(Account::isActive).count();
        long closed  = accounts.size() - active;
        double total = accounts.values().stream()
                .filter(Account::isActive).mapToDouble(Account::getBalance).sum();

        System.out.println("\n  ── Bank Summary ──");
        System.out.printf("  Total Accounts  : %d%n", accounts.size());
        System.out.printf("  Active Accounts : %d%n", active);
        System.out.printf("  Closed Accounts : %d%n", closed);
        System.out.printf("  Total Deposits  : Rs.%.2f%n%n", total);
    }

    // ─── File I/O ─────────────────────────────────────────────────────────────

    public void saveToFile() throws BankException {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(dataFile))) {
            w.write("╔══════════════════════════════════════════════════════╗");
            w.newLine();
            w.write("║       " + bankName + " — ACCOUNT RECORDS             ║");
            w.newLine();
            w.write("╚══════════════════════════════════════════════════════╝");
            w.newLine();
            w.write(String.format("%-9s | %-20s | %-15s | %-14s | %-6s | %s%n",
                    "Acct No", "Holder", "Type", "Balance", "Status", "Created"));
            w.write("─".repeat(85));
            w.newLine();
            for (Account a : accounts.values()) {
                w.write(String.format("%-9s | %-20s | %-15s | Rs.%-11.2f | %-6s | %s%n",
                        a.getAccountNo(), a.getHolderName(), a.getType(),
                        a.getBalance(), a.isActive() ? "ACTIVE" : "CLOSED", a.getCreatedDate()));
            }
            w.write("─".repeat(85));
            w.newLine();
            w.write("Total Accounts: " + accounts.size());
            w.newLine();
            System.out.println("✔  Data saved to: " + dataFile);
        } catch (IOException e) {
            throw new BankException("Failed to save: " + e.getMessage());
        }
    }

    // ─── Helper ───────────────────────────────────────────────────────────────

    private Account getAccount(String accountNo) throws BankException {
        Account acc = accounts.get(accountNo.toUpperCase());
        if (acc == null) throw new BankException("Account not found: " + accountNo);
        return acc;
    }

    public int     getTotalAccounts() { return accounts.size(); }
    public boolean hasAccounts()      { return !accounts.isEmpty(); }
}
