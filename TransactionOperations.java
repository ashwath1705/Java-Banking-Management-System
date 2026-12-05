public interface TransactionOperations {
    void deposit(double amount);
    void withdraw(double amount);
    double checkBalance();
    void showTransactionHistory();
}
