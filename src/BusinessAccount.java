public class BusinessAccount extends Account{

    BusinessAccount(String owner, double balance) {
        super(owner, balance);
    }

    @Override
    void withdraw(double amount) {
        super.withdraw(amount + amount / 100);
    }

    @Override
    double getMonthlyFee() {
        return 500;
    }
}
