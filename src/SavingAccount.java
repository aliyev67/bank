public class SavingAccount extends Account{
    private double rate;

    SavingAccount(String owner, double balance, double rate) {
        super(owner, balance);
        this.rate = rate;
    }

    void addInterest() {
        if (rate <= 0) {
            throw new IllegalArgumentException("Incorrect amount");
        }
        deposit(getBalance() * rate / 100);
    }

    public String toString() {
        return super.toString() + " (" + rate + "%)";
    }
}
