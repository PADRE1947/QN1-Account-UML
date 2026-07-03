/**
 * Abstract base class for all bank accounts.
 * Implements Statement (realization relationship).
 */
public abstract class Account implements Statement {

    protected String accountNo;
    protected double balance;

    public Account(String accountNo, double opening) {
        this.accountNo = accountNo;
        this.balance = opening;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    /**
     * Each concrete subclass defines its own withdrawal rule
     * (this is the {abstract} method from the diagram).
     */
    public abstract boolean withdraw(double amount);

    public double getBalance() {
        return balance;
    }

    @Override
    public String generateStatement() {
        return "Account No: " + accountNo + " | Balance: " + balance;
    }
}
