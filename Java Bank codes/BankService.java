import java.util.*;

public class BankService {
    private ArrayList<BankAccount> accounts = new ArrayList<>();

    public void createAccount(int accNo, String name, double balance) {
        accounts.add(new BankAccount(accNo, name, balance));
        System.out.println("Account created successfully!");
    }

    public BankAccount searchAccount(int accNo) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber() == accNo) {
                return acc;
            }
        }
        return null;
    }

    public void sortAccounts() {
        accounts.sort(Comparator.comparing(BankAccount::getAccountHolder));
        System.out.println("Accounts sorted by name.");
    }

    public void displayAccounts() {
        for (BankAccount acc : accounts) {
            System.out.println(acc);
        }
    }

    public boolean checkLoanEligibility(double balance) {
        return balance >= 50000;
    }
}