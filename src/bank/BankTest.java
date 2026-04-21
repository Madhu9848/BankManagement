package bank;

public class BankTest {
    static int passed = 0, failed = 0;

    public static void main(String[] args) throws Exception {
        System.out.println("Running Bank Management Tests...\n");
        testCreateAccount();
        testMinimumDeposit();
        testDeposit();
        testWithdraw();
        testInsufficientFunds();
        testTransfer();
        testTransactionHistory();
        testCloseAccount();
        testAccountNotFound();
        testSaveToFile();
        System.out.printf("%n── Results: %d passed, %d failed ──%n", passed, failed);
    }

    static void testCreateAccount() throws Exception {
        Bank b = new Bank("TestBank", "test.txt");
        Account a = b.createAccount("Alice", AccountType.SAVINGS, 1000);
        assert_(a != null && a.getAccountNo().startsWith("ACC"), "Create account");
        assert_(a.getBalance() == 1000,                          "Initial balance correct");
    }

    static void testMinimumDeposit() throws Exception {
        Bank b = new Bank("TestBank", "test.txt");
        try {
            b.createAccount("Bob", AccountType.SAVINGS, 100);
            assert_(false, "Below minimum deposit should throw");
        } catch (BankException e) { assert_(true, "Minimum deposit enforced"); }
    }

    static void testDeposit() throws Exception {
        Bank b = new Bank("TestBank", "test.txt");
        Account a = b.createAccount("Alice", AccountType.SAVINGS, 1000);
        b.deposit(a.getAccountNo(), 500);
        assert_(a.getBalance() == 1500, "Deposit updates balance");
    }

    static void testWithdraw() throws Exception {
        Bank b = new Bank("TestBank", "test.txt");
        Account a = b.createAccount("Alice", AccountType.SAVINGS, 1000);
        b.withdraw(a.getAccountNo(), 300);
        assert_(a.getBalance() == 700, "Withdraw updates balance");
    }

    static void testInsufficientFunds() throws Exception {
        Bank b = new Bank("TestBank", "test.txt");
        Account a = b.createAccount("Alice", AccountType.SAVINGS, 1000);
        try {
            b.withdraw(a.getAccountNo(), 5000);
            assert_(false, "Overdraft should throw");
        } catch (BankException e) { assert_(true, "Insufficient funds caught"); }
    }

    static void testTransfer() throws Exception {
        Bank b = new Bank("TestBank", "test.txt");
        Account a1 = b.createAccount("Alice", AccountType.SAVINGS, 2000);
        Account a2 = b.createAccount("Bob",   AccountType.SAVINGS, 500);
        b.transfer(a1.getAccountNo(), a2.getAccountNo(), 500);
        assert_(a1.getBalance() == 1500, "Transfer deducted from sender");
        assert_(a2.getBalance() == 1000, "Transfer credited to receiver");
    }

    static void testTransactionHistory() throws Exception {
        Bank b = new Bank("TestBank", "test.txt");
        Account a = b.createAccount("Alice", AccountType.SAVINGS, 1000);
        b.deposit(a.getAccountNo(), 500);
        b.withdraw(a.getAccountNo(), 200);
        assert_(a.getTxCount() == 3, "Transaction history records all transactions");
    }

    static void testCloseAccount() throws Exception {
        Bank b = new Bank("TestBank", "test.txt");
        Account a = b.createAccount("Alice", AccountType.SAVINGS, 500);
        b.withdraw(a.getAccountNo(), 500);
        b.closeAccount(a.getAccountNo());
        assert_(!a.isActive(), "Account closed successfully");
    }

    static void testAccountNotFound() throws Exception {
        Bank b = new Bank("TestBank", "test.txt");
        try {
            b.deposit("ACC9999", 100);
            assert_(false, "Non-existent account should throw");
        } catch (BankException e) { assert_(true, "Account not found throws exception"); }
    }

    static void testSaveToFile() throws Exception {
        Bank b = new Bank("TestBank", "test_bank.txt");
        b.createAccount("Alice", AccountType.SAVINGS, 1000);
        b.saveToFile();
        java.io.File f = new java.io.File("test_bank.txt");
        assert_(f.exists() && f.length() > 0, "Data saved to file");
        f.delete();
    }

    static void assert_(boolean c, String name) {
        if (c) { System.out.println("  ✔ PASS — " + name); passed++; }
        else   { System.out.println("  ✘ FAIL — " + name); failed++; }
    }
}
