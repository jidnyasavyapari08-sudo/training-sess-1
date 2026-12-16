public class CustomException {
    private static class InsufficientBalanceException extends Exception {
        InsufficientBalanceException(String message) {
            super(message);
        }
    }

    private static class BankAccount {
        private double balance = 5000;

        void withdraw(double amount) throws InsufficientBalanceException {
            if (amount <= 0) {
                throw new IllegalArgumentException("Amount must be greater than zero.");
            }
            if (amount > balance) {
                throw new InsufficientBalanceException(
                    "Insufficient balance. Available: " + balance
                );
            }

            balance -= amount;
            System.out.println("Withdrawal successful. Balance: " + balance);
        }
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        try {
            account.withdraw(6000);
        } catch (InsufficientBalanceException e) {
            System.out.println("Withdrawal failed: " + e.getMessage());
        }
    }
}
