package Akhipharmacy;

/**
 * Represents a product stored in AkhiPharmacy.
 *
 * This class stores information about a pharmacy product,
 * including its identification number, name, category,
 * price and available stock quantity.
 *
 * @version 1.0
 */

public class Product {
	
    // Attributes used to store product information.
    private int productId;
    private String productName;
    private String category;
    private double price;
    private int quantity;

    /**
     * Creates a product with the supplied information.
     *
     * @param productId unique identification number
     * @param productName name of the pharmacy product
     * @param category product category
     * @param price selling price of the product
     * @param quantity number of units available
     */	
    
    public Product(int productId, String productName, String category, double price, int quantity) {

    	this.productId = productId;
    	this.productName = productName;
    	this.category = category;
    	this.price = price;
    	this.quantity = quantity;
}

    // Returns the product identification number.
    public int getProductId() {
 return productId;
}

    // Returns the product name.
    	public String getProductName() {
 return productName;
}    
    
        // Returns the product category.
        public String getCategory() {
            return category;
        }

        // Returns the product price.
        public double getPrice() {
            return price;
        }

        // Returns the available stock quantity.
        public int getQuantity() {
            return quantity;
        }

        /**
         * Updates the product name.
         *
         * @param productName new product name
         */
        
        public void setProductName(String productName) {
            this.productName = productName;
        }

        /**
         * Updates the product category.
         *
         * @param category new product category
         */
        public void setCategory(String category) {
            this.category = category;
        }

        /**
         * Updates the product price.
         * Negative prices are not accepted.
         *
         * @param price new selling price
         */
        
        public void setPrice(double price) {

            if (price >= 0) {
                this.price = price;
            } else {
                System.out.println("Price cannot be negative.");
            }
        }

        /**
         * Updates the available stock quantity.
         * Negative quantities are not accepted.
         *
         * @param quantity new stock quantity
         */
        
        
        public void setQuantity(int quantity) {

            if (quantity >= 0) {
                this.quantity = quantity;
            } else {
                System.out.println("Stock quantity cannot be negative.");
            }
        }

        /**
         * Displays the product information.
         */
        
        public void displayProduct() {

            System.out.println("\n========== PRODUCT DETAILS ==========");
            System.out.println("Product ID: " + productId);
            System.out.println("Product Name: " + productName);
            System.out.println("Category: " + category);
            System.out.println("Price: £" + price);
            System.out.println("Stock Quantity: " + quantity);
            System.out.println("=====================================");
        }
    }
        
    	
 

