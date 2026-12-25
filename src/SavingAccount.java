public class SavingAccount extends Account{
    private double rate;

    SavingAccount(String owner, double balance, double rate) {
        super(owner, balance);
        if (rate <= 0) {
            throw new IllegalArgumentException("Incorrect amount");
        }
        this.rate = rate;
    }

    void addInterest() {
        double interest = getBalance() * rate / 100;
        if (interest > 0) {
            deposit(interest);
        }
    }

    @Override
    public String toString() {
        return super.toString() + " (" + rate + "%)";
    }
}
