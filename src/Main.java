import java.util.List;
import java.util.Scanner;

public class Main {
    // Simple admin credentials (for demo). In real app, store hashed credentials.
    private static final String ADMIN_USER = "admin";
    private static final String ADMIN_PASS = "admin123";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Bank bank = DataStore.load(); // load saved state

        while (true) {
            System.out.println("\n==== BANK ACCOUNT MANAGEMENT ====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Show Account Details");
            System.out.println("6. Change PIN");
            System.out.println("7. Transaction History");
            System.out.println("8. Show All Accounts");
            System.out.println("9. Admin Login");
            System.out.println("10. Exit (save data)");
            System.out.print("Enter choice: ");
            int choice = readInt(scanner);

            switch (choice) {
                case 1:
                    createAccount(scanner, bank);
                    break;
                case 2:
                    deposit(scanner, bank);
                    break;
                case 3:
                    withdraw(scanner, bank);
                    break;
                case 4:
                    checkBalance(scanner, bank);
                    break;
                case 5:
                    showDetails(scanner, bank);
                    break;
                case 6:
                    changePin(scanner, bank);
                    break;
                case 7:
                    txnHistory(scanner, bank);
                    break;
                case 8:
                    showAllAccounts(bank);
                    break;
                case 9:
                    adminMenu(scanner, bank);
                    break;
                case 10:
                    DataStore.save(bank);
                    System.out.println("Exiting. Goodbye!");
                    scanner.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            scanner.next(); // skip bad input
            System.out.print("Please enter a number: ");
        }
        int val = scanner.nextInt();
        scanner.nextLine(); // consume rest of line
        return val;
    }

    private static double readDouble(Scanner scanner) {
        while (!scanner.hasNextDouble()) {
            scanner.next();
            System.out.print("Please enter a number: ");
        }
        double val = scanner.nextDouble();
        scanner.nextLine();
        return val;
    }

    private static void createAccount(Scanner scanner, Bank bank) {
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine().trim();
        if (bank.findAccount(accNum) != null) {
            System.out.println("Account number already exists!");
            return;
        }
        System.out.print("Enter Account Holder Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter Initial Balance: ");
        double bal = readDouble(scanner);
        System.out.print("Set 4-digit PIN: ");
        int pin = readInt(scanner);
        BankAccount acc = new BankAccount(accNum, name, bal, pin);
        bank.addAccount(acc);
    }

    private static void deposit(Scanner scanner, Bank bank) {
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine().trim();
        BankAccount acc = bank.findAccount(accNum);
        if (acc == null) { System.out.println("Account not found!"); return; }
        System.out.print("Enter PIN: ");
        int pin = readInt(scanner);
        if (!acc.verifyPin(pin)) { System.out.println("Incorrect PIN!"); return; }
        System.out.print("Enter amount to deposit: ");
        double amt = readDouble(scanner);
        if (acc.deposit(amt)) {
            System.out.println("Deposited ₹" + amt);
        } else {
            System.out.println("Deposit failed (invalid amount or closed account).");
        }
    }

    private static void withdraw(Scanner scanner, Bank bank) {
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine().trim();
        BankAccount acc = bank.findAccount(accNum);
        if (acc == null) { System.out.println("Account not found!"); return; }
        System.out.print("Enter PIN: ");
        int pin = readInt(scanner);
        if (!acc.verifyPin(pin)) { System.out.println("Incorrect PIN!"); return; }
        System.out.print("Enter amount to withdraw: ");
        double amt = readDouble(scanner);
        if (acc.withdraw(amt)) {
            System.out.println("Withdrawn ₹" + amt);
        } else {
            System.out.println("Withdraw failed (insufficient balance, invalid amount, or account closed).");
        }
    }

    private static void checkBalance(Scanner scanner, Bank bank) {
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine().trim();
        BankAccount acc = bank.findAccount(accNum);
        if (acc == null) { System.out.println("Account not found!"); return; }
        System.out.print("Enter PIN: ");
        int pin = readInt(scanner);
        if (!acc.verifyPin(pin)) { System.out.println("Incorrect PIN!"); return; }
        System.out.println("Current Balance: ₹" + acc.getBalance());
    }

    private static void showDetails(Scanner scanner, Bank bank) {
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine().trim();
        BankAccount acc = bank.findAccount(accNum);
        if (acc == null) { System.out.println("Account not found!"); return; }
        System.out.print("Enter PIN: ");
        int pin = readInt(scanner);
        if (!acc.verifyPin(pin)) { System.out.println("Incorrect PIN!"); return; }
        acc.showDetails();
    }

    private static void changePin(Scanner scanner, Bank bank) {
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine().trim();
        BankAccount acc = bank.findAccount(accNum);
        if (acc == null) { System.out.println("Account not found!"); return; }
        System.out.print("Enter current PIN: ");
        int oldPin = readInt(scanner);
        System.out.print("Enter new PIN: ");
        int newPin = readInt(scanner);
        if (acc.changePin(oldPin, newPin)) {
            System.out.println("PIN changed successfully.");
        } else {
            System.out.println("Incorrect current PIN. PIN not changed.");
        }
    }

    private static void txnHistory(Scanner scanner, Bank bank) {
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine().trim();
        BankAccount acc = bank.findAccount(accNum);
        if (acc == null) { System.out.println("Account not found!"); return; }
        System.out.print("Enter PIN: ");
        int pin = readInt(scanner);
        if (!acc.verifyPin(pin)) { System.out.println("Incorrect PIN!"); return; }
        List<Transaction> txns = acc.getTransactions();
        if (txns.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }
        System.out.println("Transaction History:");
        for (Transaction t : txns) {
            System.out.println(t);
        }
    }

    private static void showAllAccounts(Bank bank) {
        List<BankAccount> all = bank.getAllAccounts();
        if (all.isEmpty()) {
            System.out.println("No accounts.");
            return;
        }
        System.out.println("All Accounts:");
        for (BankAccount a : all) {
            System.out.printf("%s | %s | Balance: ₹%.2f | Status: %s%n",
                    a.getAccountNumber(), a.getAccountHolderName(), a.getBalance(), a.isActive() ? "ACTIVE" : "CLOSED");
        }
    }

    private static void adminMenu(Scanner scanner, Bank bank) {
        System.out.print("Admin Username: ");
        String u = scanner.nextLine().trim();
        System.out.print("Admin Password: ");
        String p = scanner.nextLine().trim();
        if (!ADMIN_USER.equals(u) || !ADMIN_PASS.equals(p)) {
            System.out.println("Invalid admin credentials.");
            return;
        }
        while (true) {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. View all accounts");
            System.out.println("2. Delete an account");
            System.out.println("3. Close an account (mark inactive)");
            System.out.println("4. Back to main menu");
            System.out.print("Enter choice: ");
            int c = readInt(scanner);
            if (c == 1) {
                showAllAccounts(bank);
            } else if (c == 2) {
                System.out.print("Enter account number to delete: ");
                String accNum = scanner.nextLine().trim();
                if (bank.deleteAccount(accNum)) {
                    System.out.println("Account deleted.");
                } else {
                    System.out.println("Account not found.");
                }
            } else if (c == 3) {
                System.out.print("Enter account number to close: ");
                String accNum = scanner.nextLine().trim();
                BankAccount acc = bank.findAccount(accNum);
                if (acc != null) {
                    acc.closeAccount();
                    System.out.println("Account closed (marked inactive).");
                } else {
                    System.out.println("Account not found.");
                }
            } else if (c == 4) {
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }
}
