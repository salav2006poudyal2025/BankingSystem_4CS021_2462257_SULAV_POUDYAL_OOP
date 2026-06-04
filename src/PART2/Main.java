package PART2;

import java.util.*;

/**
 * The main application class that demonstrates account operations.
 * This class:
 * 1. Reads account data from a CSV file
 * 2. Creates Account objects from the data
 * 3. Displays account information
 */
public class Main {
    /**
     * Main entry point for the application.
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        // Initialize an empty list to store Account objects
        LinkedList<Account> accounts = new LinkedList<>();

        // Read account data from CSV file
        ReadAccount readAccounts = new ReadAccount("Accounts.csv");

        // Extract account components from the reader
        LinkedList<String> firstNames = readAccounts.getFirstNames();
        LinkedList<String> lastNames = readAccounts.getLastNames();
        LinkedList<Integer> accountNums = readAccounts.getAccounts();
        LinkedList<Integer> balances = readAccounts.getBalanced();

        // Create Account objects from the read data
        for (int i = 0; i < firstNames.size(); i++) {
            accounts.add(new Account(
                firstNames.get(i),
                lastNames.get(i),
                accountNums.get(i),
                balances.get(i)
            ));
        }

        // Display all account information
        System.out.println("Account Info:");
        for (int i = 0; i < accounts.size(); i++) {
            Account acc = accounts.get(i);
            System.out.println("Account " + acc.getAccountNumber() + ": " + 
                             acc.getFirstName() + " " + acc.getLastName() + 
                             ", Balance: " + acc.getBalance());
        }
        }
    }