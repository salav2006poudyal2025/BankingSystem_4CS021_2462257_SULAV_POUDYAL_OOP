package PART2;

import java.io.*;
import java.util.*;

/**
 * A utility class for reading account data from CSV files
 * and providing access to different data components.
 */
public class ReadAccount {
    // The path to the CSV file containing account data
    private String filePath;
    
    // Stores the parsed CSV data as arrays of strings
    private List<String[]> data;

    /**
     * Constructs a ReadAccount object and loads data from the specified file.
     * @param filePath the path to the CSV file containing account data
     */
    public ReadAccount(String filePath) {
        this.filePath = filePath;
        data = new ArrayList<>();
        readCSV();
    }

    /**
     * Reads and parses the CSV file, storing each line as a string array.
     * Each line is split by commas into individual data fields.
     */
    private void readCSV() {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            // Read each line until end of file
            while ((line = br.readLine()) != null) {
                // Split line by commas and add to data list
                data.add(line.split(","));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Retrieves all first names from the account data.
     * @return LinkedList containing all first names in order
     */
    public LinkedList<String> getFirstNames() {
        LinkedList<String> firstNames = new LinkedList<>();
        // Extract first name (index 0) from each row
        for (String[] row : data) {
            firstNames.add(row[0]);
        }
        return firstNames;
    }

    /**
     * Retrieves all last names from the account data.
     * @return LinkedList containing all last names in order
     */
    public LinkedList<String> getLastNames() {
        LinkedList<String> lastNames = new LinkedList<>();
        // Extract last name (index 1) from each row
        for (String[] row : data) {
            lastNames.add(row[1]);
        }
        return lastNames;
    }

    /**
     * Retrieves all account numbers from the account data.
     * @return LinkedList containing all account numbers in order
     */
    public LinkedList<Integer> getAccounts() {
        LinkedList<Integer> accounts = new LinkedList<>();
        // Extract and parse account number (index 2) from each row
        for (String[] row : data) {
            accounts.add(Integer.parseInt(row[2]));
        }
        return accounts;
    }

    /**
     * Retrieves all account balances from the account data.
     * @return LinkedList containing all account balances in order
     */
    public LinkedList<Integer> getBalanced() {
        LinkedList<Integer> balances = new LinkedList<>();
        // Extract and parse balance (index 3) from each row
        for (String[] row : data) {
            balances.add(Integer.parseInt(row[3]));
        }
        return balances;
    }
}