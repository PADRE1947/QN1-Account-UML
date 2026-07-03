import java.util.ArrayList;
import java.util.List;

/**
 * Customer aggregates zero or more Account objects (0..*).
 * Aggregation: accounts can exist independently of the Customer object.
 */
public class Customer {

    private final String name;
    private final List<Account> accounts = new ArrayList<>();

    public Customer(String name) {
        this.name = name;
    }

    public void addAccount(Account a) {
        accounts.add(a);
    }

    /**
     * Sum of the balances of all accounts belonging to this customer.
     */
    public double totalWorth() {
        double total = 0;
        for (Account a : accounts) {
            total += a.getBalance();
        }
        return total;
    }

    public String getName() {
        return name;
    }
}
