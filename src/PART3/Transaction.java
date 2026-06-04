package PART3;
/**
 * Provides static methods for performing financial transactions between accounts.
 * This class follows the principle of atomic transactions - operations either complete fully
 * or have no effect at all.
 */
public class Transaction {
    /**
     * Transfers a specified amount from one account to another.
     * The transfer will only occur if:
     * - Both accounts exist (non-null)
     * - The amount is positive
     * - The source account has sufficient funds  
     * This operation is atomic - either both withdrawal and deposit succeed, or neither occurs.
     * @param from   The source account to withdraw from (must not be null)
     * @param to     The destination account to deposit to (must not be null)
     * @param amount The amount to transfer (must be positive and ≤ source account balance)
     * @throws IllegalArgumentException if any preconditions are not met
     * @throws NullPointerException if either account parameter is null
     */
    public static void transfer(Account from, Account to, int amount) {
        // Validate input parameters
        if (from == null || to == null) {
            throw new NullPointerException("Both accounts must be non-null");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Transfer amount must be positive");
        }
        if (from.getBalance() < amount) {
            throw new IllegalArgumentException("Insufficient funds for transfer");
        }

        // Perform the atomic transfer
        from.withdraw(amount);
        to.deposit(amount);
    }
}