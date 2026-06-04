package PART1;

/**
 * Demonstrates basic banking operations including:
 * - Account creation
 * - Deposits and withdrawals
 * - Funds transfer between accounts
 */
public class Main {
    
    /**
     * Main method that executes the banking demonstration.
     * @param args Command line arguments (not used in this example)
     */
    public static void main(String[] args) {
        // Create two bank accounts with initial balances
        Account account1 = new Account("Jeffrey", "Ting", 1, 2000);
        Account account2 = new Account("Hiran", "Patel", 2, 1000);

        // Display initial account information
        System.out.println("Account 1: " + account1.getFirstName() + " " + account1.getLastName() +
                         ", Balance: " + account1.getBalance());
        System.out.println("Account 2: " + account2.getFirstName() + " " + account2.getLastName() +
                         ", Balance: " + account2.getBalance());

        // Perform deposit operation on Account 1
        account1.deposit(250);
        System.out.println("\nAfter depositing 250 into Account 1:");
        System.out.println("Account 1: " + account1.getFirstName() + " " + account1.getLastName() +
                         ", Balance: " + account1.getBalance());

        // Perform withdrawal operation on Account 2
        account2.withdraw(500);
        System.out.println("\nAfter withdrawing 500 from Account 2:");
        System.out.println("Account 2: " + account2.getFirstName() + " " + account2.getLastName() +
                         ", Balance: " + account2.getBalance());

        // Perform funds transfer between accounts
        Transaction t = new Transaction();
        t.transfer(account1, account2, 250);
        System.out.println("\nAfter transferring 250 from Account 1 to Account 2:");

        // Display final account balances
        System.out.println("\nFinal Account 1: " + account1.getFirstName() + " " + account1.getLastName() +
                         ", Balance: " + account1.getBalance());
        System.out.println("Final Account 2: " + account2.getFirstName() + " " + account2.getLastName() +
                         ", Balance: " + account2.getBalance());
    }
}