import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Scanner;

public class BankingManagementSystem {
    private static final Scanner scanner = new Scanner(System.in);
    private static final HashMap<Long, BankAccount> accounts =
            new HashMap<Long, BankAccount>();

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    depositMoney();
                    break;
                case 3:
                    withdrawMoney();
                    break;
                case 4:
                    checkBalance();
                    break;
                case 5:
                    viewTransactionHistory();
                    break;
                case 6:
                    viewAccountDetails();
                    break;
                case 7:
                    running = false;
                    System.out.println("Thank you for using Java Banking Management System.");
                    break;
                default:
                    System.out.println("Invalid choice. Select 1 to 7.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n========== JAVA BANKING MANAGEMENT SYSTEM ==========");
        System.out.println("1. Create Savings Account");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Check Balance");
        System.out.println("5. View Transaction History");
        System.out.println("6. View Account Details");
        System.out.println("7. Exit");
    }

    private static void createAccount() {
        System.out.println("\n--- Create Account ---");
        long accountNumber = readLong("Enter account number: ");

        if (accounts.containsKey(accountNumber)) {
            System.out.println("An account with this number already exists.");
            return;
        }

        String name = readText("Enter account holder name: ");
        double openingBalance = readDouble("Enter opening balance (minimum Rs. 500): ");

        if (openingBalance < 500) {
            System.out.println("A savings account requires an opening balance of at least Rs. 500.");
            return;
        }

        try {
            BankAccount account = new SavingsAccount(accountNumber, name, openingBalance);
            accounts.put(accountNumber, account);
            System.out.println("Savings account created successfully.");
            account.displayAccountDetails();
        } catch (IllegalArgumentException e) {
            System.out.println("Unable to create account: " + e.getMessage());
        }
    }

    private static BankAccount findAccount() {
        long accountNumber = readLong("Enter account number: ");
        BankAccount account = accounts.get(accountNumber);

        if (account == null) {
            System.out.println("Account not found. Create an account first.");
        }
        return account;
    }

    private static void depositMoney() {
        BankAccount account = findAccount();
        if (account != null) {
            account.deposit(readDouble("Enter deposit amount: "));
        }
    }

    private static void withdrawMoney() {
        BankAccount account = findAccount();
        if (account != null) {
            account.withdraw(readDouble("Enter withdrawal amount: "));
        }
    }

    private static void checkBalance() {
        BankAccount account = findAccount();
        if (account != null) {
            System.out.printf("Available balance: Rs. %.2f%n", account.checkBalance());
        }
    }

    private static void viewTransactionHistory() {
        BankAccount account = findAccount();
        if (account != null) {
            System.out.println("\n--- Transaction History ---");
            account.showTransactionHistory();
        }
    }

    private static void viewAccountDetails() {
        BankAccount account = findAccount();
        if (account != null) {
            account.displayAccountDetails();
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static long readLong(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                long value = Long.parseLong(scanner.nextLine().trim());
                if (value > 0) {
                    return value;
                }
                System.out.println("Enter a positive account number.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid account number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(scanner.nextLine().trim());
                if (Double.isFinite(value)) {
                    return value;
                }
                System.out.println("Enter a valid finite amount.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount.");
            }
        }
    }

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("This field cannot be empty.");
        }
    }
}
