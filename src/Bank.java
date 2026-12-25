import java.util.HashMap;
import java.util.Map;

public class Bank {
    private Map<String, Account> accounts = new HashMap<>();

    void addAccount(Account account) {
        if (accounts.containsKey(account.getOwner())) throw new IllegalArgumentException("Account already exists");
        accounts.put(account.getOwner(), account);
    }

    void printAll() {
        for(Account account : accounts.values()) {
            System.out.println(account + ", fee: " + account.getMonthlyFee());
        }
    }

    Account findByOwner(String owner) {
        Account account = accounts.get(owner);
        if (account == null) throw new IllegalArgumentException("Account not found");
        return account;
    }

    void transfer(String from, String to, double amount) {
        Account first = findByOwner(from);
        Account second = findByOwner(to);

        first.transfer(second, amount);
    }
}
