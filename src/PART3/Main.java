package PART3;

import java.util.LinkedList;

/**
 * The main application class that serves as the entry point for the banking system.
 * This class:
 * 1. Reads account data from a CSV file
 * 2. Creates Account objects from the read data
 * 3. Initializes and displays the GUI with the account data
 */
public class Main {
    
    /**
     * The main entry point for the banking application.
      
     * @param args Command line arguments (not currently used)
      
     * Program Flow:
     * 1. Creates a ReadAccount instance to read from "Accounts.csv"
     * 2. Constructs Account objects from the read data
     * 3. Initializes the GUI with the account data
      
     * Expected CSV Format:
     * firstName,lastName,accountNumber,balance
     */
    public static void main(String[] args) {
        // Initialize account reader and load data from CSV file
        ReadAccount reader = new ReadAccount("Accounts.csv");
        
        // Create a LinkedList to store Account objects
        LinkedList<Account> accounts = new LinkedList<>();

        // Process each account record from the CSV file
        for (int i = 0; i < reader.getFirstNames().size(); i++) {
            // Extract account details for current record
            String fName = reader.getFirstNames().get(i);
            String lName = reader.getLastNames().get(i);
            int accNum = reader.getAccounts().get(i);
            int bal = reader.getBalances().get(i);
            
            // Create new Account object and add to the list
            accounts.add(new Account(fName, lName, accNum, bal));
        }

        // Initialize and display the GUI with the loaded accounts
        new GUI(accounts);
    }
}