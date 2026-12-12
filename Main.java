/** Entry point: sets up sample data and launches the ATM. */
public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank("Java National Bank");
        bank.addAccount(new Account("1001", "Alice", "1234", 5000.00));
        bank.addAccount(new Account("1002", "Bob",   "4321", 2500.00));
        bank.addAccount(new Account("1003", "Carol",  "1111", 100.00));

        new ATM(bank).start();
    }
}
