import java.util.ArrayList;
import java.util.List;

public class Bank {
    private List<Account> accounts = new ArrayList<>();

    void addAccount(Account account) {
        accounts.add(account);
    }

    void printAll() {
        for(Account account : accounts) {
            System.out.println(account);
        }
    }
}
