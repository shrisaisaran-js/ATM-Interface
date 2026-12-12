import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** A bank account. Fields are private; access is through methods (encapsulation). */
public class Account {
    private final String accountId;
    private final String holderName;
    private String pin;
    private double balance;
    private final ArrayList<Transaction> history = new ArrayList<>();

    public Account(String accountId, String holderName, String pin, double openingBalance) {
        this.accountId = accountId;
        this.holderName = holderName;
        this.pin = pin;
        this.balance = openingBalance;
    }

    public String getAccountId() { return accountId; }
    public String getHolderName() { return holderName; }
    public double getBalance() { return balance; }

    public boolean validatePin(String attempt) { return pin.equals(attempt); }
    public void setPin(String newPin) { this.pin = newPin; }

    public boolean hasSufficientFunds(double amount) { return balance >= amount; }

    /** Returns false (and changes nothing) if amount is invalid or funds are insufficient. */
    public boolean withdraw(double amount) {
        if (amount <= 0 || !hasSufficientFunds(amount)) return false;
        balance -= amount;
        history.add(new Transaction(Transaction.Type.WITHDRAWAL, amount, balance, "ATM withdrawal"));
        return true;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) return false;
        balance += amount;
        history.add(new Transaction(Transaction.Type.DEPOSIT, amount, balance, "ATM deposit"));
        return true;
    }

    /** Debits this account and logs it. Called by Bank.transfer(). */
    boolean debitForTransfer(double amount, String toAccountId) {
        if (amount <= 0 || !hasSufficientFunds(amount)) return false;
        balance -= amount;
        history.add(new Transaction(Transaction.Type.TRANSFER_OUT, amount, balance, "To account " + toAccountId));
        return true;
    }

    /** Credits this account and logs it. Called by Bank.transfer(). */
    void creditFromTransfer(double amount, String fromAccountId) {
        balance += amount;
        history.add(new Transaction(Transaction.Type.TRANSFER_IN, amount, balance, "From account " + fromAccountId));
    }

    public List<Transaction> getHistory() { return Collections.unmodifiableList(history); }
}
