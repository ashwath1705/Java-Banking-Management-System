public class SavingsAccount extends BankAccount {
    private static final double MINIMUM_BALANCE = 500.00;

    public SavingsAccount(long accountNumber, String accountHolder, double openingBalance) {
        super(accountNumber, accountHolder, openingBalance);
    }

    @Override
    public String getAccountType() {
        return "Savings";
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than zero.");
            return;
        }

        if (checkBalance() - amount < MINIMUM_BALANCE) {
            System.out.printf("Withdrawal denied. Maintain minimum balance of Rs. %.2f.%n",
                    MINIMUM_BALANCE);
            return;
        }

        super.withdraw(amount);
    }
}
