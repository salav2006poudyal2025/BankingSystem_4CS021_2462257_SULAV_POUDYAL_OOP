package PART2;

/**
 * Represents a bank account that extends the Customer class.
 * Manages account-specific information including account number and balance,
 * along with deposit and withdrawal operations.
 */
public class Account extends Customer {
    // The unique identifier for this account
    private int accountNumber;
    
    // The current balance of this account
    private int balance;

    /**
     * Constructs a new Account with customer and account details.
     * @param firstName the account holder's first name
     * @param lastName the account holder's last name
     * @param accountNumber the unique account number
     * @param balance the initial account balance
     */
    public Account(String firstName, String lastName, int accountNumber, int balance) {
        super(firstName, lastName);
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    /**
     * Gets the account number.
     * @return the account number
     */
    public int getAccountNumber() {
        return accountNumber;
    }

    /**
     * Gets the current account balance.
     * @return the current balance
     */
    public int getBalance() {
        return balance;
    }

    /**
     * Deposits the specified amount into the account.
     * Only positive amounts will be processed.
     * @param amount the amount to deposit (must be positive)
     */
    public void deposit(int amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    /**
     * Withdraws the specified amount from the account.
     * Only positive amounts that don't exceed the balance will be processed.
     * @param amount the amount to withdraw (must be positive and <= balance)
     */
    public void withdraw(int amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }
}