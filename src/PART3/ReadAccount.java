package PART3;

import java.io.*;
import java.util.*;

/**
 * Handles reading and writing of account data to/from CSV files.
 * This class provides functionality to:
 * - Read account data from a CSV file and store it in separate collections
 * - Write account data from a LinkedList of Account objects to a CSV file
 */

public class ReadAccount {
    // Collections to store different components of account data
    private List<String> firstNames = new ArrayList<>();    // Stores customer first names
    private List<String> lastNames = new ArrayList<>();     // Stores customer last names
    private List<Integer> accountNumbers = new ArrayList<>(); // Stores account numbers
    private List<Integer> balances = new ArrayList<>();      // Stores account balances

    /**
     * Constructs a ReadAccount object and immediately loads data from the specified file.
     * Expected file format: firstName,lastName,accountNumber,balance (one account per line)
      
     * @param filename The path to the CSV file containing account data
     * @throws RuntimeException if there's an error reading the file (wrapped IOException)
     */
    public ReadAccount(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length != 4) {
                    System.err.println("Skipping malformed line: " + line);
                    continue;
                }
                firstNames.add(parts[0]);
                lastNames.add(parts[1]);
                accountNumbers.add(Integer.parseInt(parts[2]));
                balances.add(Integer.parseInt(parts[3]));
            }
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to read account data from file: " + filename, e);
        }
    }

    /**
     * Gets the list of first names read from the file.
      
     * @return List of customer first names
     */
    public List<String> getFirstNames() {
        return firstNames;
    }

    /**
     * Gets the list of last names read from the file.
      
     * @return List of customer last names
     */
    public List<String> getLastNames() {
        return lastNames;
    }

    /**
     * Gets the list of account numbers read from the file.
      
     * @return List of account numbers
     */
    public List<Integer> getAccounts() {
        return accountNumbers;
    }

    /**
     * Gets the list of account balances read from the file.
      
     * @return List of account balances
     */
    public List<Integer> getBalances() {
        return balances;
    }

    /**
     * Writes account data to a CSV file in the format: firstName,lastName,accountNumber,balance
      
     * @param filename The path to the output CSV file
     * @param accounts LinkedList of Account objects to be written to the file
     * @throws RuntimeException if there's an error writing to the file (wrapped IOException)
     */
    public void writeToCSV(String filename, LinkedList<Account> accounts) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            for (Account acc : accounts) {
                String line = String.join(",",
                    acc.getFirstName(),
                    acc.getLastName(),
                    String.valueOf(acc.getAccountNumber()),
                    String.valueOf(acc.getBalance())
                );
                bw.write(line);
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to write account data to file: " + filename, e);
        }
    }
}