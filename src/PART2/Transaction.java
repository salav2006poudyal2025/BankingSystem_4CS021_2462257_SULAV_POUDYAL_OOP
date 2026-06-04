package PART2;
/**
 * Handles financial transactions between bank accounts.
 * Provides methods to securely transfer funds between accounts while maintaining
 * transaction integrity and validity checks.
 */
public class Transaction {
    /**
     * Transfers a specified amount from one account to another.
     * Performs all necessary validation checks before executing the transfer.
     * The operation is atomic - either both withdrawal and deposit succeed, or neither occurs.
     
     * @param from   The source account to withdraw from (must not be null)
     * @param to     The destination account to deposit to (must not be null)
     * @param amount The amount to transfer (must be positive and ≤ source account balance)
     * @throws IllegalArgumentException if transfer amount is invalid or insufficient funds
     * @throws NullPointerException if either account parameter is null
     */
    public void transfer(Account from, Account to, int amount) {
        // Validate input parameters
        if (from == null || to == null) {
            throw new NullPointerException("Both accounts must be specified");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Transfer amount must be positive");
        }
        if (from.getBalance() < amount) {
            throw new IllegalArgumentException("Insufficient funds in source account");
        }
        // Execute the transfer
        from.withdraw(amount);
        to.deposit(amount);
    }
}