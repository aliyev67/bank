public class SavingAccount extends Account{
    private double rate;

    SavingAccount(String owner, double balance, double rate) {
        super(owner, balance);
        this.rate = rate;
    }

    void addInterest() {
        deposit(getBalance() * rate / 100);
    }
}
