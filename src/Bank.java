import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Bank {
    private Map<String, Account> accounts = new HashMap<>();

    void addAccount(Account account) {
        accounts.put(account.getOwner(), account);
    }

    void printAll() {
        for(Account account : accounts.values()) {
            System.out.println(account + ", fee: " + account.getMonthlyFee());
        }
    }

    Account findByOwner(String owner) {
        if (accounts.get(owner) == null) throw new IllegalArgumentException("Account not found");
        return accounts.get(owner);
    }

    void transfer(String from, String to, double amount) {
        Account first = findByOwner(from);
        Account second = findByOwner(to);

        first.transfer(second, amount);
    }
}
