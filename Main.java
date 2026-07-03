public class Main {
    public static void main(String[] args) {
        // Create a payment account with initial balance
        PaymentAccount account = new PaymentAccount(1000.0);
        System.out.println("Initial balance: $" + account.getBalance());

        // Test deposit
        account.deposit(500.0);
        System.out.println("After deposit of $500: $" + account.getBalance());

        // Test withdraw
        try {
            account.withdraw(300.0);
            System.out.println("After withdrawal of $300: $" + account.getBalance());
        } catch (InsufficientFundsException e) {
            System.out.println("Withdrawal failed: " + e.getMessage());
        }

        // Test insufficient funds
        try {
            account.withdraw(2000.0);
            System.out.println("After withdrawal of $2000: $" + account.getBalance());
        } catch (InsufficientFundsException e) {
            System.out.println("Withdrawal failed: " + e.getMessage());
        }

        System.out.println("Final balance: $" + account.getBalance());
    }
}
