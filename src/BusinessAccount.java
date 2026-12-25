public class BusinessAccount extends Account{

    BusinessAccount(String owner, double balance) {
        super(owner, balance);
    }

    void withdraw(double amount) {
        super.withdraw(amount + amount / 100);
    }
}
