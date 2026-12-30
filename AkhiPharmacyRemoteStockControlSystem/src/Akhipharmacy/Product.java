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
     * Creates a pharmacy product after validating its details.
     *
     * @param productId unique product identification number
     * @param productName name of the product
     * @param category product category
     * @param price selling price
     * @param quantity available stock
     *
     * @throws IllegalArgumentException if product details are invalid
     */
    public Product(int productId, String productName,
                   String category, double price, int quantity) {

        if (productId <= 0) {
            throw new IllegalArgumentException(
                "Product ID must be greater than zero."
            );
        }

        if (productName == null || productName.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Product name cannot be empty."
            );
        }

        if (category == null || category.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Product category cannot be empty."
            );
        }

        if (Double.isNaN(price) || Double.isInfinite(price) || price < 0) {
            throw new IllegalArgumentException(
                "Product price must be a valid non-negative number."
            );
        }

        if (quantity < 0) {
            throw new IllegalArgumentException(
                "Stock quantity cannot be negative."
            );
        }

        this.productId = productId;
        this.productName = productName.trim();
        this.category = category.trim();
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

            if (productName == null || productName.trim().isEmpty()) {
                throw new IllegalArgumentException(
                    "Product name cannot be empty."
                );
            }

            this.productName = productName.trim();
        }

        /**
         * Updates the product category.
         *
         * @param category new product category
         */
        public void setCategory(String category) {

            if (category == null || category.trim().isEmpty()) {
                throw new IllegalArgumentException(
                    "Product category cannot be empty."
                );
            }

            this.category = category.trim();
        }

        /**
         * Updates the product price.
         *
         * @param price new selling price
         */
        public void setPrice(double price) {

            if (Double.isNaN(price) || Double.isInfinite(price) || price < 0) {
                throw new IllegalArgumentException(
                    "Price must be a valid non-negative number."
                );
            }

            this.price = price;
        }

        /**
         * Updates the stock quantity.
         *
         * @param quantity new stock quantity
         */
        public void setQuantity(int quantity) {

            if (quantity < 0) {
                throw new IllegalArgumentException(
                    "Stock quantity cannot be negative."
                );
            }

            this.quantity = quantity;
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
        
    	
 

