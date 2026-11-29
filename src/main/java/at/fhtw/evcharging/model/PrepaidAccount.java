package at.fhtw.evcharging.model;

/**
 * Prepaid account of a customer. A new account starts with a balance of 0.00.
 * Top-ups and payments are part of MVP Part 2 and therefore not implemented yet.
 */
public class PrepaidAccount {

    private final String accountId;
    private final double balance;

    public PrepaidAccount(String accountId) {
        this.accountId = accountId;
        this.balance = 0.0;
    }

    public String getAccountId() {
        return accountId;
    }

    public double getBalance() {
        return balance;
    }

    @Override
    public String toString() {
        return String.format("%s (balance: EUR %.2f)", accountId, balance);
    }
}
