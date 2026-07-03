public class Main {
    public static void main(String[] args) {

        SavingsAccount sa = new SavingsAccount("SA001", 100000, 5);
        CurrentAccount ca = new CurrentAccount("CA001", 50000, 20000);

        Customer customer = new Customer("Padre Mukisa");
        customer.addAccount(sa);
        customer.addAccount(ca);

        sa.deposit(20000);
        sa.addInterest();
        System.out.println(sa.generateStatement());

        boolean savingsResult = sa.withdraw(1000000); // should fail, exceeds balance
        System.out.println("Savings overdraw attempt succeeded? " + savingsResult);

        boolean currentResult = ca.withdraw(60000); // allowed via overdraft
        System.out.println("Current account overdraft withdrawal succeeded? " + currentResult);
        System.out.println(ca.generateStatement());

        System.out.println(customer.getName() + "'s total worth: " + customer.totalWorth());
    }
}
