
import java.util.HashMap;
import java.util.Map;

public class Bank {
    private Map<Integer, Account> accounts = new HashMap<>();
    private int nextAccountNumber = 1001;

    public Account createAccount(String name, String type, double deposit) {
        Account acc = new Account(nextAccountNumber++, name, type, deposit);
        accounts.put(acc.getAccountNumber(), acc);
        return acc;
    }

    public Account getAccount(int accNo) {
        return accounts.get(accNo);
    }

    public void deposit(int accNo, double amount) {
        Account acc = accounts.get(accNo);
        if (acc != null) acc.deposit(amount);
    }

    public boolean withdraw(int accNo, double amount) {
        Account acc = accounts.get(accNo);
        if (acc != null) return acc.withdraw(amount);
        return false;
    }

    public boolean transfer(int from, int to, double amount) {
        Account a1 = accounts.get(from);
        Account a2 = accounts.get(to);

        if (a1 == null || a2 == null) return false;

        if (a1.withdraw(amount)) {
            a2.deposit(amount);
            return true;
        }
        return false;
    }
}
