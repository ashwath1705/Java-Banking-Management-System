# Java Banking Management System

A menu-driven console application demonstrating object-oriented programming concepts in Java.

## Features
- Create a savings account
- Deposit money
- Withdraw money
- Check account balance
- View transaction history
- View account details
- Validate input and handle invalid values

## OOP concepts demonstrated
- **Classes and objects:** `BankAccount`, `SavingsAccount`, `Transaction`
- **Constructors:** initialize account and transaction objects
- **Encapsulation:** private fields with controlled public methods
- **Inheritance:** `SavingsAccount` extends `BankAccount`
- **Polymorphism:** overridden `withdraw()` and `getAccountType()` methods
- **Abstraction:** abstract `BankAccount` class
- **Interface implementation:** `BankAccount` implements `TransactionOperations`
- **Access modifiers:** private, public, protected/default concepts

## Project structure
```text
Java-Banking-Management-System/
├── src/
│   ├── TransactionOperations.java
│   ├── Transaction.java
│   ├── BankAccount.java
│   ├── SavingsAccount.java
│   └── BankingManagementSystem.java
└── README.md
```

## Requirements
- JDK 8 or later
- Visual Studio Code (optional) with Extension Pack for Java

## Compile and run

Open this project folder in VS Code. In the terminal, run:

### Windows PowerShell
```powershell
javac -d out src/*.java
java -cp out BankingManagementSystem
```

### macOS / Linux
```bash
mkdir -p out
javac -d out src/*.java
java -cp out BankingManagementSystem
```

## Important notes
- This is an educational console project, not a real banking system.
- Account data and transaction history are held in memory and reset when the application exits.
- The savings account example enforces a minimum balance of Rs. 500.
- Do not use real account numbers or sensitive personal information.

## Author
Java Development Intern
