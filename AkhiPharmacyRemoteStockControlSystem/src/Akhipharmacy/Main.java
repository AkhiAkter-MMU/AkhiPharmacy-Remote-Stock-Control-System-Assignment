package Akhipharmacy;

import java.util.Scanner;
import java.util.ArrayList;


/**
 * AkhiPharmacy Remote Stock Control System.
 *
 * This class provides the starting point for the application.
 * It welcomes the user and displays a menu for managing pharmacy products.
 *
 * @version 1.0
 */

public class Main {
	
	
    /**
     * Starts the application and handles menu selections.
     *
     * @param args command-line arguments
     */	

	public static void main(String[] args) {
		
		
        // Create an example pharmacy product.
        Product medicine = new Product(101, "Paracetamol 500 mg", "Pain Relief" , 2.50, 100);

        // Display the product information.
        medicine.displayProduct();
        
		
		// Scanner allows the user to enter information.
		Scanner scanner = new Scanner(System.in);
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

                    System.out.println("\nThank you for using AkhiPharmacy.");
                    System.out.println("Application closed.");
                    break;
                    
                    
                    
                    
                default:
                    System.out.println(
                        "Invalid option. Please select a number from 1 to 5."
                    );
            }
			
				
			
		} while (choice != 6);

        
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
	

} // End of Main class
