package PART3;

/**
 * Represents a bank customer with basic personal information.
 * This class stores and manages customer's first and last names.
 */

public class Customer {
    private String firstName;  // Customer's first name
    private String lastName;   // Customer's last name

    /**
     * Constructs a new Customer instance with the specified names.
      
     * @param firstName The customer's first name
     * @param lastName  The customer's last name
     */
    
    public Customer(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }


    public String getFirstName() {
        return firstName;
    }


    public void setFirstName(String name) {
        this.firstName = name;
    }


    public String getLastName() {
        return lastName;
    }


    
    public void setLastName(String name) {
        this.lastName = name;
    }
}