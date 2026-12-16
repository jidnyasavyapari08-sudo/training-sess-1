public class BankAccount {
    public static void main(String[] args) {
        Account account = new Account("Jizz", 1000);
        account.deposit(500);
        account.displayBalance();
    }
}

class Account {
    private String accountHolder;
    private double balance;

    Account(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    void displayBalance() {
        System.out.println(accountHolder + ": " + balance);
    }
}