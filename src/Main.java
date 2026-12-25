public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        Account islam = new RegularAccount("Islam", 1500);
        Account company = new BusinessAccount("Company", 1000);
        SavingAccount aliya = new SavingAccount("Aliya", 500, 10);
        Notifier sms = new SmsNotifier();
        Notifier email = new EmailNotifier();

        islam.deposit(500);
        email.send("You added 500$ to your account");
        company.transfer(aliya, 200);
        sms.send("Transfer completed");
        aliya.addInterest();

        bank.addAccount(islam);
        bank.addAccount(company);
        bank.addAccount(aliya);

        try {
            islam.transfer(company, 100000);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        bank.transfer("Islam", "Aliya", 100);

        try {
            bank.transfer("Islam", "Bob", 100);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            bank.addAccount(new RegularAccount("Islam", 0));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        bank.printAll();
    }
}