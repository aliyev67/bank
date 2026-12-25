import java.util.Scanner;

public class Main {
    static void main() {
        Account first = new Account("Islam", 1500);
        Account second = new Account("Daniyar", 300);

        try {
            first.deposit(500);
        }
        catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        try {
            second.withdraw(400);
        }
        catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        try {
            first.transfer(second, 300);
        }
        catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        System.out.println(first);
        System.out.println(second);

        SavingAccount savings = new SavingAccount("Aliya", 1000, 10);
        try {
            savings.addInterest();
        }
        catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println(savings);

        BusinessAccount business = new BusinessAccount("Company", 100000);
        business.withdraw(5000);
        System.out.println(business);
    }
}

