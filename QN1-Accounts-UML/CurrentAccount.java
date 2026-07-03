/**
 * CurrentAccount: allowed to go negative, but only up to the overdraft limit.
 */
public class CurrentAccount extends Account {

    private final double overdraft; // maximum negative balance allowed

    public CurrentAccount(String accountNo, double opening, double overdraft) {
        super(accountNo, opening);
        this.overdraft = overdraft;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) return false;
        if (balance - amount < -overdraft) return false; // exceeds overdraft
        balance -= amount;
        return true;
    }
}