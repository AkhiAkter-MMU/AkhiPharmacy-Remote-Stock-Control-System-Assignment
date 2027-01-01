package Akhipharmacy;

/**
 * Represents a customer registered with AkhiPharmacy.
 *
 * Stores the customer's identification number,
 * name, email address and telephone number.
 *
 * @version 1.0
 */
public class Customer {

    // Customer attributes.
    private int customerId;
    private String customerName;
    private String email;
    private String telephone;

    /**
     * Creates a customer using the supplied information.
     *
     * @param customerId unique customer identification number
     * @param customerName customer's full name
     * @param email customer's email address
     * @param telephone customer's telephone number
     */
    public Customer(int customerId, String customerName,String email, String telephone) {

        
    	if (customerId <= 0) {
            throw new IllegalArgumentException("Customer ID must be greater than zero.");
        }

        this.customerId = customerId;

        setCustomerName(customerName);
        setEmail(email);
        setTelephone(telephone);
    }

    /**
     * Returns the customer's ID.
     *
     * @return customer identification number
     */
    public int getCustomerId() {
        return customerId;
    }

    /**
     * Returns the customer's name.
     *
     * @return customer name
     */
    public String getCustomerName() {
        return customerName;
    }

    /**
     * Returns the customer's email.
     *
     * @return email address
     */
    public String getEmail() {
        return email;
    }

    /**
     * Returns the customer's telephone number.
     *
     * @return telephone number
     */
    public String getTelephone() {
        return telephone;
    }

    /**
     * Updates the customer's name.
     *
     * @param customerName new customer name
     */
    public void setCustomerName(String customerName) {

        if (customerName == null || customerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer name cannot be empty.");
        }

        this.customerName = customerName.trim();
    }

    /**
     * Updates the customer's email address.
     *
     * @param email new email address
     */
    public void setEmail(String email) {

        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Please enter a valid email address.");
        }

        this.email = email.trim();
    }

    /**
     * Updates the customer's telephone number.
     *
     * @param telephone new telephone number
     */
    public void setTelephone(String telephone) {

        if (telephone == null || telephone.trim().isEmpty()) {
            throw new IllegalArgumentException("Telephone number cannot be empty.");
        }

        this.telephone = telephone.trim();
    }

    /**
     * Displays the customer's information.
     */
    public void displayCustomer() {

        System.out.println("\n********** CUSTOMER DETAILS *************");
        System.out.println("Customer ID: " + customerId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Email: " + email);
        System.out.println("Telephone: " + telephone);
        System.out.println("*******************************************");
   
    } // End of displayCustomer() method
} // End of Customer class