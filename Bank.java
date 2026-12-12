import java.util.HashMap;
import java.util.Map;

/** Holds all accounts, authenticates users, and performs transfers between accounts. */
public class Bank {
    private final String name;
    private final Map<String, Account> accounts = new HashMap<>();

    public Bank(String name) { this.name = name; }

    public String getName() { return name; }

    public void addAccount(Account account) { accounts.put(account.getAccountId(), account); }

    public Account findAccount(String accountId) { return accounts.get(accountId); }

    /** Returns the Account if ID and PIN match, otherwise null. */
    public Account authenticate(String userId, String pin) {
        Account acc = accounts.get(userId);
        return (acc != null && acc.validatePin(pin)) ? acc : null;
    }

    public enum TransferResult { SUCCESS, INSUFFICIENT_FUNDS, RECIPIENT_NOT_FOUND, SAME_ACCOUNT, INVALID_AMOUNT }

    public TransferResult transfer(Account from, String toId, double amount) {
        if (amount <= 0) return TransferResult.INVALID_AMOUNT;
        if (from.getAccountId().equals(toId)) return TransferResult.SAME_ACCOUNT;
        Account to = accounts.get(toId);
        if (to == null) return TransferResult.RECIPIENT_NOT_FOUND;
        if (!from.hasSufficientFunds(amount)) return TransferResult.INSUFFICIENT_FUNDS;

        from.debitForTransfer(amount, toId);
        to.creditFromTransfer(amount, from.getAccountId());
        return TransferResult.SUCCESS;
    }
}
