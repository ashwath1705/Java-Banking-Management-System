import java.util.ArrayList;

public abstract class BankAccount implements TransactionOperations {
    private final long accountNumber;
    private final String accountHolder;
    private double balance;
    private final ArrayList<Transaction> transactions;

    public BankAccount(long accountNumber, String accountHolder, double openingBalance) {
        if (accountNumber <= 0) {
            throw new IllegalArgumentException("Account number must be positive.");
        }
        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder name cannot be empty.");
        }
        if (openingBalance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        }

        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder.trim();
        this.balance = openingBalance;
        this.transactions = new ArrayList<Transaction>();

        if (openingBalance > 0) {
            transactions.add(new Transaction("OPENING", openingBalance, balance));
        }
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    @Override
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be greater than zero.");
            return;
        }
        balance += amount;
        transactions.add(new Transaction("DEPOSIT", amount, balance));
        System.out.printf("Deposit successful. New balance: Rs. %.2f%n", balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than zero.");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient balance. Withdrawal cancelled.");
            return;
        }
        balance -= amount;
        transactions.add(new Transaction("WITHDRAW", amount, balance));
        System.out.printf("Withdrawal successful. New balance: Rs. %.2f%n", balance);
    }

    @Override
    public double checkBalance() {
        return balance;
    }

    @Override
    public void showTransactionHistory() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions available.");
            return;
        }

        System.out.printf("%-12s %-16s %-16s %s%n",
                "TYPE", "AMOUNT", "BALANCE AFTER", "DATE & TIME");
        System.out.println("--------------------------------------------------------------------------");
        for (Transaction transaction : transactions) {
            transaction.display();
        }
    }

    public abstract String getAccountType();

    public void displayAccountDetails() {
        System.out.println("\nAccount Number : " + accountNumber);
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Account Type   : " + getAccountType());
        System.out.printf("Balance        : Rs. %.2f%n", balance);
    }
}
