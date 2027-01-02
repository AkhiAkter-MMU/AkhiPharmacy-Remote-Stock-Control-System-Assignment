package Akhipharmacy;

import java.util.ArrayList;


/*
 * Represents a customer order in Akhipharmacy.
 * 
 * An order belong to one customer and can contain multiple pharmacy products.
 * 
 * 
 * @version 1.0
 * 
 */

@SuppressWarnings("unused")
public class Order {
	
	// Attributes used to store order information.
	private int orderId;
	private Customer customer;
	private ArrayList<Product> products;
	private ArrayList<Integer> quantities;
	private String status;
	
	/*
	 * Creates a new order for a registered customer.
	 * 
	 * @param orderId unique identification number.
	 * @param customer customer placing the order.
	 * 
	 */
	public Order(int orderId, Customer customer) {
		
		if (orderId <=0) {
			throw new IllegalArgumentException("Order ID must be greater than zero");
			
		}
		
		if (customer == null) {
			throw new IllegalArgumentException("An order must belong to a customer");
		
		}
		
		this.orderId = orderId;
		this.customer = customer;
		
		
		// Initialise the lists used to store ordered products.
		this.products = new ArrayList<Product>();
		this.quantities = new ArrayList<Integer>();
		
		this.status = "Pending";
		
	}
	
	
	/*
	 * Returns the order ID.
	 * 
	 * @return order identification number
	 */
	public Customer getCustomer() {
		return customer;	
	}
	
	
	/*
	 * Returns the order status.
	 * 
	 * @return current order status
	 */
	public String getStatus() {
		return status;
	}
	
	/*
	 * Update the order status.
	 * 
	 * @param status new order status
	 */
	public void setStatus(String status) {
		if (status == null || status.trim().isEmpty()) {
			throw new IllegalArgumentException("Order status cannot be empty");
		}
		
		this.status = status.trim();
		
	}
	
	/*
	 * Adds a product and its quantity to the order.
	 * 
	 * @param product product being ordered.
	 * @param quantity number of units ordered.
	 */
	public void addProduct(Product product, int quantity)
{
	
		if (product == null) {
			throw new IllegalArgumentException("A valid product must be selected.");
			
		}
	
	
		if (quantity <= 0) {
			throw new IllegalArgumentException("Order quantity must be greater than zero."); 
			
		}
		
		   // Add the product to the order.
	    products.add(product);

	    // Store the quantity ordered.
	    quantities.add(quantity);
	    
	    
} // End of addProduct() method
	
	
		/*
		 * Calculates the total value of the order.
		 * 
		 * @param total order amount
		 */
		public double calculateTotal() {
			
			double total = 0;
			
			for (int i = 0; i < products.size(); i++) {
				
				Product product = products.get(i);
				int quantity = quantities.get(i);
				
				total += product.getPrice() * quantity;
				
				
			}
			
			return total;
			
		}
		
		
		/*
		 * Display the order information.
		 */
		public void displayOrder() {
			
			System.out.println("\n********** ORDER DETAILS **********");
			System.out.println("Order ID: " + orderId);
			System.out.println("Customer: " + customer.getCustomerName());
			System.out.println("Status: " + status);
			
			System.out.println("\nProducts Ordered:");
			
			for (int i= 0; i < products.size(); i++) {
			
				Product product = products.get(i);
				int quantity = quantities.get(i);
				
				System.out.println(product.getProductName() + " | Quantity: " + quantity + " | Price: £" + product.getPrice());
				
			}
			
			System.out.println("Total: £" + calculateTotal());
			
			System.out.println("******************************");
			
		}

		/**
		 * Returns the number of product entries in the order.
		 *
		 * @return number of product entries
		 */
		public int getProductCount() {
		    return products.size();
		}

		/**
		 * Returns a product at the specified position.
		 *
		 * @param index position of the product
		 * @return product at the given position
		 */
		public Product getProductAt(int index) {
		    return products.get(index);
		}

		/**
		 * Returns the quantity ordered for a product.
		 *
		 * @param index position of the product
		 * @return quantity ordered
		 */
		public int getQuantityAt(int index) {
		    return quantities.get(index);
		}


		public int getOrderId() {
			// TODO Auto-generated method stub
			return orderId;
		}
		
}



