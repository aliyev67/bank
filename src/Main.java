import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);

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
    }
}

