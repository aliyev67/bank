import java.util.ArrayList;
import java.util.List;

public class Bank {
    private List<Account> accounts = new ArrayList<>();

    void addAccount(Account account) {
        accounts.add(account);
    }

    void printAll() {
        for(Account account : accounts) {
            System.out.println(account + ", fee: " + account.getMonthlyFee());
        }
    }

    Account findByOwner(String owner) {
        for(Account account : accounts) {
            if(account.getOwner().equals(owner)) return account;
        }
        throw new IllegalArgumentException("Account not found");
    }

    void transfer(String from, String to, double amount) {
        Account first = findByOwner(from);
        Account second = findByOwner(to);

        first.transfer(second, amount);
    }
}
