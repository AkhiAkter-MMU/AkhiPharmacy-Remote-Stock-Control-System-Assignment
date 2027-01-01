package Akhipharmacy;

import java.util.Scanner;
import java.util.ArrayList;
import java.io.IOException;




/*
 * AkhiPharmacy Remote Stock Control System.
 *
 * This class provides the starting point for the application.
 * It welcomes the user and displays a menu for managing pharmacy products.
 *
 * @version 1.0
 */

public class Main {
	
	
    /*
     * Starts the application and handles menu selections.
     *
     * @param args command-line arguments
     */	

	public static void main(String[] args) {
		
		System.out.println(
			    "Working directory: " + System.getProperty("user.dir"));
		
		// Create a sample customer.
		Customer testCustomer = new Customer(
		    201,
		    "Sarah Ahmed",
		    "sarah@example.com",
		    "07123456789"
		);

		// Create a sample pharmacy product.
		Product testProduct = new Product(
		    101,
		    "Paracetamol 500 mg",
		    "Pain Relief",
		    2.50,
		    100
		);

		// Create a new order for the customer.
		Order testOrder = new Order(301, testCustomer);

		// Add two units of the product to the order.
		testOrder.addProduct(testProduct, 2);

		// Display the order details.
		testOrder.displayOrder();	
		
		// Stores the registered pharmacy customers.
		ArrayList<Customer> customer = new ArrayList<>();
		
		
        // Create an example pharmacy product.
        Product medicine = new Product(101, "Paracetamol 500 mg", "Pain Relief" , 2.50, 100);

        // Display the product information.
        medicine.displayProduct();
        
		
		// Scanner allows the user to enter information.
		Scanner scanner = new Scanner(System.in);
		
		//Temporary open customer management for testing.
		customerMenu(scanner, customer);
		
		
		// Stores all registered pharmacy customers.
		ArrayList<Customer> customers = new ArrayList<Customer>();
		
		
		
		
		// Stores the option selected by the user.
		int choice = 0;
		
		
		// Display the welcome message.
		System.out.println("********************************");
		System.out.println("           WELCOME              ");
		System.out.println("              TO                ");
		System.out.println("          AKHIPHARMACY          ");
		System.out.println("   REMOTE STOCK CONTROL SYSTEM  ");
		System.out.println("********************************");
		
		// Keep displaying the menu until the user exits.
		do {
			
			System.out.println("\n****************** MAIN MANU **************");
			System.out.println("1. Add New Product");
			System.out.println("2. View Product");
			System.out.println("3. Edit Product");
			System.out.println("4. Delete Product");
			System.out.println("5. Customer Management");
			System.out.println("6. Exit");
			System.out.println("*********************************************");
			
			
			System.out.print("Please select an option (1-6): ");
			
			
			// Check whether the user entered a valid number.
			
			if (scanner.hasNextInt()) {
				
				choice = scanner.nextInt();
			} else {
				
				System.out.println("Invalid input. Please enter a number between 1 and 5");
				
				
				scanner.nextLine();
				continue;
				
			}
			
			// Perform an action based on the selected option.
            switch (choice) {

                case 1:
                	System.out.println("*** ADD NEW PRODUCT ***");

                    // Read the product ID.
                    int productId = readInt(scanner,"Enter Product ID: ");

                    // Read the product name.
                    System.out.print("Enter Product Name: ");
                    String productName = scanner.nextLine();

                    // Read the product category.
                    System.out.print("Enter Product Category: ");
                    String category = scanner.nextLine();

                    // Read the product price.
                    double price = readDouble(scanner,"Enter Product Price: £");

                    // Read the product quantity.
                    int quantity = readInt(scanner,"Enter Product Quantity: ");

                    // Create a new product.
                    try {

                        medicine = new Product(productId,productName,category,price,quantity);

                        System.out.println("Product added successfully!");

                        medicine.displayProduct();

                    } catch (IllegalArgumentException e) {

                        System.out.println("Unable to add product: " + e.getMessage());
                    }
                    
                    break;

                    
                case 2:
                    System.out.println("You have selected: View Product.");
                    
                    break;

                case 3:

                    System.out.println("\n*** EDIT PRODUCT ***");

                    // Check whether a product exists.
                    if (medicine == null) {
                        System.out.println("No product available to edit.");
                        break;
                    }

                    System.out.println("Current product details:");
                    medicine.displayProduct();

                    // Collect the updated product information.
                    System.out.print("Enter new Product Name: ");
                    String newName = scanner.nextLine();

                    System.out.print("Enter new Product Category: ");
                    String newCategory = scanner.nextLine();

                    double newPrice = readDouble(scanner,"Enter new Product Price: £");

                    int newQuantity = readInt(scanner,"Enter new Stock Quantity: ");

                    // Validate all details before changing the product.
                    try {

                        Product updatedMedicine = new Product(medicine.getProductId(),newName,newCategory,newPrice,newQuantity);

                        // Replace the old product only when validation succeeds.
                        medicine = updatedMedicine;

                        System.out.println("Product updated successfully!");

                    } catch (IllegalArgumentException e) {

                        System.out.println(
                            "Unable to update product: " + e.getMessage()
                        );

                        System.out.println(
                            "The original product details have been kept."
                        );
                    }

                    break;

                case 4:
                    System.out.println(
                        "You have selected: Delete Product."
                    );
                    break;

                case 5:

                    customerMenu(scanner, customers);
                    break;

                case 6:

                	System.out.println("\nSaving AkhiPharmacy records...");

                    try {

                    	ArrayList<Order> orders = new ArrayList<>();
						FileManager.saveAll(medicine,customers,orders);

                        System.out.println(
                            "Product, customer and order records saved successfully."
                        );

                    } catch (IOException e) {

                        System.out.println(
                            "Unable to save all records: " + e.getMessage()
                        );
                    }

                    System.out.println("Thank you for using AkhiPharmacy.");
                    System.out.println("Application closed.");
                    break;
                    
                    
                    
                    
                default:
                    System.out.println(
                        "Invalid option. Please select a number from 1 to 5."
                    );
            }
			
				
			
		} while (choice != 6);

		// Save pharmacy records before closing the application.
		try {

			ArrayList<Order> orders = new ArrayList<>();
			
			
			FileManager.saveAll(
		        medicine,
		        customers,
		        orders
		    );

		    System.out.println(
		        "Pharmacy records saved successfully!"
		    );

		} catch (IOException e) {

		    System.out.println(
		        "Unable to save pharmacy records: " + e.getMessage()
		    );
		}
		
		// Close the Scanner when the application finishes.
        scanner.close();
		

	} // End of main() method
	
	 private static void customerMenu(Scanner scanner, ArrayList<Customer> customers) {
		// TODO Auto-generated method stub
		
	}

	 /**
     * Reads an integer safely from the keyboard.
     *
     * @param scanner Scanner used for input
     * @param message Message displayed to the user
     * @return the entered integer
     */
    public static int readInt(Scanner scanner, String message) {

        while (true) {

            System.out.print(message);

            if (scanner.hasNextInt()) {

                int value = scanner.nextInt();
                scanner.nextLine();

                return value;

            } else {

                System.out.println(
                    "Invalid input. Please enter a whole number."
                );

                scanner.nextLine();
            }
        }
    } // End of readInt() method
    
    
    /**
     * Reads a decimal number safely from the keyboard.
     *
     * @param scanner Scanner used for input
     * @param message Message displayed to the user
     * @return the entered decimal number
     */
    public static double readDouble(Scanner scanner, String message) {

        while (true) {

            System.out.print(message);

            if (scanner.hasNextDouble()) {

                double value = scanner.nextDouble();

                scanner.nextLine();

                return value;

            } else {

                System.out.println(
                    "Invalid input. Please enter a valid number."
                );

                scanner.nextLine();
            }
        }
    } // End of readDouble() method
	
    /**
     * Displays the customer management menu.
     *
     * @param scanner Scanner used for keyboard input
     * @param customers list of registered customers
     */
    public static void customerMenu1(
            Scanner scanner,
            ArrayList<Customer> customers) {

        int customerChoice = 0;

        do {

            System.out.println("\n====== CUSTOMER MANAGEMENT ======");
            System.out.println("1. Add New Customer");
            System.out.println("2. View All Customers");
            System.out.println("3. View Specific Customer");
            System.out.println("4. Edit Customer");
            System.out.println("5. Delete Customer");
            System.out.println("6. Return to Main Menu");

            customerChoice = readInt(
                scanner,
                "Please select an option (1-6): "
            );

            switch (customerChoice) {

                case 1:

                    System.out.println("\n--- ADD CUSTOMER ---");

                    int customerId = readInt(
                        scanner,
                        "Enter Customer ID: "
                    );

                    // Check whether the ID already exists.
                    boolean exists = false;

                    for (Customer customer : customers) {
                        if (customer.getCustomerId() == customerId) {
                            exists = true;
                            break;
                        }
                    }

                    if (exists) {
                        System.out.println(
                            "A customer with this ID already exists."
                        );
                        break;
                    }

                    System.out.print("Enter Customer Name: ");
                    String customerName = scanner.nextLine();

                    System.out.print("Enter Email Address: ");
                    String email = scanner.nextLine();

                    System.out.print("Enter Telephone Number: ");
                    String telephone = scanner.nextLine();

                    try {

                        Customer newCustomer = new Customer(
                            customerId,
                            customerName,
                            email,
                            telephone
                        );

                        customers.add(newCustomer);

                        System.out.println(
                            "Customer added successfully!"
                        );

                    } catch (IllegalArgumentException e) {

                        System.out.println(
                            "Unable to add customer: " + e.getMessage()
                        );
                    }

                    break;

                case 2:

                    System.out.println("\n--- ALL CUSTOMERS ---");

                    if (customers.isEmpty()) {

                        System.out.println(
                            "No customers are currently registered."
                        );

                    } else {

                        for (Customer customer : customers) {
                            customer.displayCustomer();
                        }
                    }

                    break;

                case 3:

                    System.out.println("\n--- VIEW CUSTOMER ---");

                    int searchId = readInt(
                        scanner,
                        "Enter Customer ID: "
                    );

                    boolean found = false;

                    for (Customer customer : customers) {

                        if (customer.getCustomerId() == searchId) {

                            customer.displayCustomer();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Customer not found.");
                    }

                    break;

                case 4:

                    System.out.println("\n--- EDIT CUSTOMER ---");

                    int editId = readInt(
                        scanner,
                        "Enter Customer ID: "
                    );

                    Customer customerToEdit = null;

                    for (Customer customer : customers) {

                        if (customer.getCustomerId() == editId) {
                            customerToEdit = customer;
                            break;
                        }
                    }

                    if (customerToEdit == null) {

                        System.out.println("Customer not found.");
                        break;
                    }

                    customerToEdit.displayCustomer();

                    System.out.print("Enter New Customer Name: ");
                    String newName = scanner.nextLine();

                    System.out.print("Enter New Email Address: ");
                    String newEmail = scanner.nextLine();

                    System.out.print("Enter New Telephone Number: ");
                    String newTelephone = scanner.nextLine();

                    try {

                        // Validate all changes before replacing the customer.
                        Customer updatedCustomer = new Customer(
                            customerToEdit.getCustomerId(),
                            newName,
                            newEmail,
                            newTelephone
                        );

                        int index = customers.indexOf(customerToEdit);

                        customers.set(index, updatedCustomer);

                        System.out.println(
                            "Customer updated successfully!"
                        );

                    } catch (IllegalArgumentException e) {

                        System.out.println(
                            "Unable to update customer: " + e.getMessage()
                        );
                    }

                    break;

                case 5:

                    System.out.println("\n--- DELETE CUSTOMER ---");

                    int deleteId = readInt(
                        scanner,
                        "Enter Customer ID: "
                    );

                    Customer customerToDelete = null;

                    for (Customer customer : customers) {

                        if (customer.getCustomerId() == deleteId) {
                            customerToDelete = customer;
                            break;
                        }
                    }

                    if (customerToDelete == null) {

                        System.out.println("Customer not found.");
                        break;
                    }

                    customerToDelete.displayCustomer();

                    System.out.print(
                        "Are you sure you want to delete this customer? (yes/no): "
                    );

                    String confirmation = scanner.nextLine();

                    if (confirmation.equalsIgnoreCase("yes")) {

                        customers.remove(customerToDelete);

                        System.out.println(
                            "Customer deleted successfully!"
                        );

                    } else {

                        System.out.println(
                            "Customer deletion cancelled."
                        );
                    }

                    break;

                case 6:

                    System.out.println("Thank you for using AkhiPharmacy.");
                    System.out.println("Application closed.");

                    break;

                default:

                    System.out.println(
                        "Invalid option. Please select 1-6."
                    );
            }

        } while (customerChoice != 6);
        
     // Save pharmacy records before closing the application.
        try {

            ArrayList<Order> orders = new ArrayList<>();

            Product medicine = null;
			FileManager.saveAll(
                medicine,
                customers,
                orders
            );

            System.out.println(
                "Pharmacy records saved successfully!"
            );

        } catch (IOException e) {

            System.out.println(
                "Unable to save pharmacy records: " + e.getMessage()
            );
        }

        // Close the Scanner when the application finishes.
        scanner.close();
        
    } // End of cusromerMenu() method.
    
} // End of Main class
