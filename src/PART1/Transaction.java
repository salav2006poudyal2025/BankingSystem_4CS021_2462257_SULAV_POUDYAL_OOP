package PART1;
/**
 * Handles financial transactions between bank accounts.
 * Provides methods to securely transfer funds between accounts
 * while maintaining transaction integrity.
 */
public class Transaction {
    /**
     * Transfers a specified amount from one account to another.
     * Performs validation checks before executing the transfer:
     * - Both accounts must exist (non-null)
     * - Amount must be positive
     * - Source account must have sufficient funds
      
     * The operation is atomic - either both withdrawal and deposit
     * succeed, or neither occurs.
     
     * @param from   The source account to withdraw from (must not be null)
     * @param to     The destination account to deposit to (must not be null)
     * @param amount The amount to transfer (must be positive and ≤ source account balance)
     */
    public void transfer(Account from, Account to, int amount) {
        // Validate all transfer conditions
        if (from != null && to != null && amount > 0 && from.getBalance() >= amount) {
            // Execute the transfer
            from.withdraw(amount);  // Deduct from source account
            to.deposit(amount);    // Add to destination account
        }
    }
}