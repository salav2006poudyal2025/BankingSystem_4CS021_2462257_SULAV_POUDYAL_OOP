package PART3;

/**
 * Represents a bank account associated with a customer.
 * Inherits from the Customer class to access customer details.
 */
public class Account extends Customer {
    private int accountNumber;  // Unique identifier for the account
    private int balance;       // Current balance of the account

    /**
     * Constructs a new Account instance.
      
     * @param firstName      The first name of the account holder
     * @param lastName       The last name of the account holder
     * @param accountNumber  The unique account number
     * @param balance        The initial account balance
     */
    public Account(String firstName, String lastName, int accountNumber, int balance) {
        super(firstName, lastName);
        this.accountNumber = accountNumber;
        this.balance = balance;
    }


    public int getAccountNumber() {
        return accountNumber;
    }


    public int getBalance() {
        return balance;
    }

    /**
     * Deposits a specified amount into the account.
     * Only positive amounts will be processed.
      
     * @param amount The amount to deposit (must be positive)
     */
    public void deposit(int amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    /**
     * Withdraws a specified amount from the account.
     * Only positive amounts that don't exceed the balance will be processed.
     
     * @param amount The amount to withdraw (must be positive and <= balance)
     */
    public void withdraw(int amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }
}