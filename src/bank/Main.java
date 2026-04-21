package bank;

import java.util.Scanner;

public class Main {
    private static final Scanner sc   = new Scanner(System.in);
    private static final Bank    bank = new Bank("JavaBank", "bank_data.txt");

    public static void main(String[] args) {
        printBanner();
        boolean running = true;
        while (running) {
            printMenu();
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1"  -> createAccount();
                case "2"  -> deposit();
                case "3"  -> withdraw();
                case "4"  -> transfer();
                case "5"  -> checkBalance();
                case "6"  -> viewDetails();
                case "7"  -> viewHistory();
                case "8"  -> bank.displayAllAccounts();
                case "9"  -> bank.displaySummary();
                case "10" -> closeAccount();
                case "11" -> saveData();
                case "0"  -> { running = false; System.out.println("\nThank you for banking with us! 👋\n"); }
                default   -> System.out.println("  ⚠  Invalid option.\n");
            }
        }
        sc.close();
    }

    static void printBanner() {
        System.out.println();
        System.out.println("  ██████╗  █████╗ ███╗   ██╗██╗  ██╗");
        System.out.println("  ██╔══██╗██╔══██╗████╗  ██║██║ ██╔╝");
        System.out.println("  ██████╔╝███████║██╔██╗ ██║█████╔╝ ");
        System.out.println("  ██╔══██╗██╔══██║██║╚██╗██║██╔═██╗ ");
        System.out.println("  ██████╔╝██║  ██║██║ ╚████║██║  ██╗");
        System.out.println("  ╚═════╝ ╚═╝  ╚═╝╚═╝  ╚═══╝╚═╝  ╚═╝");
        System.out.println("         BANK MANAGEMENT SYSTEM v1.0");
        System.out.println("  ─────────────────────────────────────");
    }

    static void printMenu() {
        System.out.println("\n  ┌──────────────────────────────────────┐");
        System.out.println("  │              MAIN MENU               │");
        System.out.println("  ├──────────────────────────────────────┤");
        System.out.println("  │   1.  Create Account                 │");
        System.out.println("  │   2.  Deposit Money                  │");
        System.out.println("  │   3.  Withdraw Money                 │");
        System.out.println("  │   4.  Transfer Money                 │");
        System.out.println("  │   5.  Check Balance                  │");
        System.out.println("  │   6.  Account Details                │");
        System.out.println("  │   7.  Transaction History            │");
        System.out.println("  │   8.  View All Accounts              │");
        System.out.println("  │   9.  Bank Summary                   │");
        System.out.println("  │  10.  Close Account                  │");
        System.out.println("  │  11.  Save Data to File              │");
        System.out.println("  │   0.  Exit                           │");
        System.out.println("  └──────────────────────────────────────┘");
    }

    static void createAccount() {
        System.out.println("\n  ── Create Account ──");
        try {
            String name    = prompt("  Holder Name");
            System.out.println("  Types: SAVINGS, CURRENT, FIXED_DEPOSIT");
            String typeStr = prompt("  Account Type").toUpperCase();
            AccountType type = AccountType.valueOf(typeStr);
            double deposit = Double.parseDouble(prompt("  Initial Deposit (Rs.)"));
            bank.createAccount(name, type, deposit);
        } catch (BankException e)           { System.out.println("  ✘ " + e.getMessage()); }
        catch (IllegalArgumentException e)  { System.out.println("  ✘ Invalid account type."); }
    }

    static void deposit() {
        System.out.println("\n  ── Deposit ──");
        try {
            String accNo  = prompt("  Account Number");
            double amount = Double.parseDouble(prompt("  Amount (Rs.)"));
            bank.deposit(accNo, amount);
        } catch (BankException e)          { System.out.println("  ✘ " + e.getMessage()); }
        catch (NumberFormatException e)    { System.out.println("  ✘ Invalid amount."); }
    }

    static void withdraw() {
        System.out.println("\n  ── Withdraw ──");
        try {
            String accNo  = prompt("  Account Number");
            double amount = Double.parseDouble(prompt("  Amount (Rs.)"));
            bank.withdraw(accNo, amount);
        } catch (BankException e)          { System.out.println("  ✘ " + e.getMessage()); }
        catch (NumberFormatException e)    { System.out.println("  ✘ Invalid amount."); }
    }

    static void transfer() {
        System.out.println("\n  ── Transfer Money ──");
        try {
            String from   = prompt("  From Account No");
            String to     = prompt("  To Account No");
            double amount = Double.parseDouble(prompt("  Amount (Rs.)"));
            bank.transfer(from, to, amount);
        } catch (BankException e)          { System.out.println("  ✘ " + e.getMessage()); }
        catch (NumberFormatException e)    { System.out.println("  ✘ Invalid amount."); }
    }

    static void checkBalance() {
        System.out.println("\n  ── Check Balance ──");
        try { bank.displayBalance(prompt("  Account Number")); }
        catch (BankException e) { System.out.println("  ✘ " + e.getMessage()); }
    }

    static void viewDetails() {
        System.out.println("\n  ── Account Details ──");
        try { bank.displayAccountDetails(prompt("  Account Number")); }
        catch (BankException e) { System.out.println("  ✘ " + e.getMessage()); }
    }

    static void viewHistory() {
        System.out.println("\n  ── Transaction History ──");
        try { bank.displayTransactionHistory(prompt("  Account Number")); }
        catch (BankException e) { System.out.println("  ✘ " + e.getMessage()); }
    }

    static void closeAccount() {
        System.out.println("\n  ── Close Account ──");
        try { bank.closeAccount(prompt("  Account Number")); }
        catch (BankException e) { System.out.println("  ✘ " + e.getMessage()); }
    }

    static void saveData() {
        try { bank.saveToFile(); }
        catch (BankException e) { System.out.println("  ✘ " + e.getMessage()); }
    }

    static String prompt(String msg) { System.out.print(msg + ": "); return sc.nextLine(); }
}
