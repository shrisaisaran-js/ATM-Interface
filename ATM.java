import java.util.List;
import java.util.Scanner;

/** The user interface: login flow and main menu. */
public class ATM {
    private static final int MAX_ATTEMPTS = 3;

    private final Bank bank;
    private final Scanner scanner = new Scanner(System.in);

    public ATM(Bank bank) { this.bank = bank; }

    public void start() {
        System.out.println("=========================================");
        System.out.println("   Welcome to " + bank.getName() + " ATM");
        System.out.println("=========================================");

        Account account = login();
        if (account == null) {
            System.out.println("\nToo many incorrect attempts. Access denied.");
            return;
        }
        System.out.println("\nLogin successful. Welcome, " + account.getHolderName() + "!");
        menuLoop(account);
    }

    private Account login() {
        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {
            System.out.print("\nUser ID: ");
            String id = readLine();
            System.out.print("PIN: ");
            String pin = readLine();

            Account acc = bank.authenticate(id, pin);
            if (acc != null) return acc;

            int left = MAX_ATTEMPTS - attempt;
            if (left > 0) System.out.println("Invalid User ID or PIN. Attempts remaining: " + left);
        }
        return null;
    }

    private void menuLoop(Account account) {
        boolean running = true;
        while (running) {
            System.out.println("\n------------- MAIN MENU -------------");
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Quit");
            System.out.printf("Current balance: %.2f%n", account.getBalance());
            System.out.print("Choose an option (1-5): ");

            String choice = readLine();
            switch (choice) {
    case "1" -> showHistory(account);
    case "2" -> withdraw(account);
    case "3" -> deposit(account);
    case "4" -> transfer(account);
    case "5" -> {
        System.out.println("\nThank you for banking with us. Goodbye!");
        running = false;
    }
    default -> System.out.println("Invalid option. Please enter a number from 1 to 5.");
}
        }
    }

    private void showHistory(Account account) {
        List<Transaction> history = account.getHistory();
        System.out.println("\n--------- TRANSACTION HISTORY ---------");
        if (history.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }
        for (int i = 0; i < history.size(); i++) {
            System.out.printf("%2d. %s%n", i + 1, history.get(i));
        }
    }

    private void withdraw(Account account) {
        double amount = readAmount("Enter amount to withdraw: ");
        if (amount < 0) return;
        if (!account.hasSufficientFunds(amount)) {
            System.out.println("Insufficient Funds");
            return;
        }
        account.withdraw(amount);
        System.out.printf("Please take your cash. New balance: %.2f%n", account.getBalance());
    }

    private void deposit(Account account) {
        double amount = readAmount("Enter amount to deposit: ");
        if (amount < 0) return;
        account.deposit(amount);
        System.out.printf("Deposit successful. New balance: %.2f%n", account.getBalance());
    }

    private void transfer(Account account) {
        System.out.print("Enter recipient account ID: ");
        String toId = readLine();
        double amount = readAmount("Enter amount to transfer: ");
        if (amount < 0) return;

        switch (bank.transfer(account, toId, amount)) {
    case SUCCESS -> System.out.printf("Transferred %.2f to account %s. New balance: %.2f%n",
            amount, toId, account.getBalance());
    case INSUFFICIENT_FUNDS -> System.out.println("Insufficient Funds");
    case RECIPIENT_NOT_FOUND -> System.out.println("Recipient account not found.");
    case SAME_ACCOUNT -> System.out.println("You cannot transfer to your own account.");
    case INVALID_AMOUNT -> System.out.println("Invalid amount.");
}
    }

    /** Reads a positive amount; returns -1 if input is invalid. */
    private double readAmount(String prompt) {
        System.out.print(prompt);
        try {
            double value = Double.parseDouble(readLine());
            if (value > 0 && !Double.isInfinite(value)) return value;
        } catch (NumberFormatException ignored) { }
        System.out.println("Invalid amount. Please enter a positive number.");
        return -1;
    }

    private String readLine() {
        return scanner.hasNextLine() ? scanner.nextLine().trim() : "5";
    }
}