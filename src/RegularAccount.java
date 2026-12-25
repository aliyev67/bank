public class RegularAccount extends Account{

    RegularAccount(String owner, double balance) {
        super(owner, balance);
    }

    @Override
    double getMonthlyFee() {
        return 100;
    }
}
