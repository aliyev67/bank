public class Main {
    public static void main(String[] args) {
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

        try {
            islam.transfer(company, 100000);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println(islam + ", fee: " + islam.getMonthlyFee());
        System.out.println(company + ", fee: " + company.getMonthlyFee());
        System.out.println(aliya + ", fee: " + aliya.getMonthlyFee());
    }
}