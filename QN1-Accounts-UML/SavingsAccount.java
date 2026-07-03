/**
 * SavingsAccount: cannot go below zero balance.
 * Earns interest via addInterest().
 */
public class SavingsAccount extends Account {

    private final double rate; // interest rate in percent, e.g. 5 means 5%

    public SavingsAccount(String accountNo, double opening, double rate) {
        super(accountNo, opening);
        this.rate = rate;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) return false;          // invalid request
        if (balance - amount < 0) return false;  // would go below zero
        balance -= amount;
        return true;
    }

    public void addInterest() {
        balance += balance * (rate / 100.0);
    }
}