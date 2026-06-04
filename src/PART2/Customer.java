package PART2;

/**
 * Represents a bank customer with personal identification information.
 * Stores and manages customer's first and last names.
 */
public class Customer {
    // The customer's first name
    private String firstName;
    
    // The customer's last name
    private String lastName;

    /**
     * Constructs a new Customer with specified names.
     * @param firstName the customer's first name
     * @param lastName the customer's last name
     */
    public Customer(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    /**
     * Gets the customer's first name.
     * @return the current first name
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Updates the customer's first name.
     * @param name the new first name to set
     */
    public void setFirstName(String name) {
        this.firstName = name;
    }

    /**
     * Gets the customer's last name.
     * @return the current last name
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Updates the customer's last name.
     * @param name the new last name to set
     */
    public void setLastName(String name) {
        this.lastName = name;
    }
}