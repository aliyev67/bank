public abstract class Account {
    private String owner;
    private double balance;

    Account (String owner, double balance) {
        this.owner = owner;
        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative");
        }
        this.balance = balance;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public double getBalance() {
        return balance;
    }

    void deposit(double amount) {
        if (amount <= 0){
            throw new IllegalArgumentException("Incorrect amount");
        }
        balance += amount;
    }

    void withdraw(double amount) {
        if (amount <= 0){
            throw new IllegalArgumentException("Incorrect amount");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Not enough money");
        }
        balance -= amount;
    }

    void transfer(Account account, double amount) {
        withdraw(amount);
        account.deposit(amount);
    }

    abstract double getMonthlyFee();

    @Override
    public String toString() {
        return owner + " : " + balance;
    }
}
