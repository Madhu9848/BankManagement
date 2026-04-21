# 🏦 Bank Management System — Java Console Application

A fully-featured bank management system built in Java demonstrating OOP, HashMap, Transaction History, and File I/O.

## 🧠 Concepts Demonstrated

| Concept | Where Used |
|---|---|
| `HashMap<String, Account>` | O(1) account lookup by account number |
| OOP — `Account` class | Encapsulates balance, transactions, status |
| `enum AccountType` | SAVINGS, CURRENT, FIXED_DEPOSIT |
| `ArrayList<Transaction>` | Full transaction history per account |
| `enum Transaction.Type` | DEPOSIT, WITHDRAWAL, TRANSFER_IN, TRANSFER_OUT |
| File I/O (`BufferedWriter`) | Saves all account data to file |
| Exception Handling | Custom `BankException` throughout |
| Java Streams | Sort accounts, calculate totals |

## 📁 Project Structure

```
BankManagement/
├── src/
│   └── bank/
│       ├── Account.java         # OOP model with transaction history
│       ├── AccountType.java     # Enum: SAVINGS/CURRENT/FIXED_DEPOSIT
│       ├── Transaction.java     # Single transaction record
│       ├── Bank.java            # HashMap logic + all operations
│       ├── BankException.java   # Custom exception
│       ├── Main.java            # Console UI (11 menu options)
│       └── BankTest.java        # Unit tests
└── README.md
```

## ✨ Features

- ✅ Create account (SAVINGS / CURRENT / FIXED_DEPOSIT)
- ✅ Deposit money
- ✅ Withdraw with insufficient funds check
- ✅ Transfer between two accounts
- ✅ Check balance
- ✅ Full transaction history with timestamps
- ✅ View all accounts
- ✅ Bank summary (total deposits, active accounts)
- ✅ Close account
- ✅ Save all data to file

## 🚀 How to Run

```bash
cd BankManagement/src
javac bank/*.java
java bank.Main
```

### Run Tests
```bash
java bank.BankTest
```

## 💡 Key Design Decisions

1. **`HashMap<String, Account>`** — O(1) lookup vs O(n) ArrayList search — critical for banking performance
2. **`Transaction` inner history** — Each account owns its history; no separate list needed
3. **`enum` for types** — Type-safe, no invalid strings possible
4. **Transfer as atomic operation** — Both debit and credit happen together
5. **Nested `ArrayList<Transaction>`** — Unlimited history per account without extra data structure
