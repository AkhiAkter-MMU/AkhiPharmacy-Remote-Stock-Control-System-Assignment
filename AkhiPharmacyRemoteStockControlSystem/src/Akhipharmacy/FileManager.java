package Akhipharmacy;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Handles saving AkhiPharmacy records to CSV files.
 *
 * Product, customer and order records are saved
 * separately so they can be loaded in a later stage.
 *
 * @version 1.0
 */
public class FileManager {

    /**
     * Prepares a text value for storage in CSV format.
     *
     * Commas, quotation marks and line breaks
     * are handled using CSV quotation rules.
     *
     * @param value text to be stored
     * @return escaped CSV value
     */
    private static String csvValue(String value) {

        if (value == null) {
            return "";
        }

        return "\"" + value.replace("\"", "\"\"") + "\"";
    }

    /**
     * Saves the currently registered pharmacy product.
     *
     * @param medicine product to save, or null if none exists
     * @throws IOException if the file cannot be written
     */
    public static void saveProducts(Product medicine)
            throws IOException {

        try (BufferedWriter writer =
                new BufferedWriter(
                    new FileWriter("products.csv"))) {

            writer.write(
                "productId,productName,category,price,quantity"
            );

            writer.newLine();

            if (medicine != null) {

                writer.write(
                    medicine.getProductId() + "," +
                    csvValue(medicine.getProductName()) + "," +
                    csvValue(medicine.getCategory()) + "," +
                    medicine.getPrice() + "," +
                    medicine.getQuantity()
                );

                writer.newLine();
            }
        }
    }

    /**
     * Saves all registered customers.
     *
     * @param customers list of customers
     * @throws IOException if the file cannot be written
     */
    public static void saveCustomers(
            ArrayList<Customer> customers)
            throws IOException {

        try (BufferedWriter writer =
                new BufferedWriter(
                    new FileWriter("customers.csv"))) {

            writer.write(
                "customerId,customerName,email,telephone"
            );

            writer.newLine();

            for (Customer customer : customers) {

                writer.write(
                    customer.getCustomerId() + "," +
                    csvValue(customer.getCustomerName()) + "," +
                    csvValue(customer.getEmail()) + "," +
                    csvValue(customer.getTelephone())
                );

                writer.newLine();
            }
        }
    }

    /**
     * Saves all customer orders and their product entries.
     *
     * Each ordered product is written as a separate row.
     *
     * @param orders list of orders
     * @throws IOException if the file cannot be written
     */
    public static void saveOrders(
            ArrayList<Order> orders)
            throws IOException {

        try (BufferedWriter writer =
                new BufferedWriter(
                    new FileWriter("orders.csv"))) {

            writer.write(
                "orderId,customerId,status,productId,quantity"
            );

            writer.newLine();

            for (Order order : orders) {

                for (int i = 0;
                        i < order.getProductCount();
                        i++) {

                    Product product = order.getProductAt(i);

                    writer.write(
                        order.getOrderId() + "," +
                        order.getCustomer().getCustomerId() + "," +
                        csvValue(order.getStatus()) + "," +
                        product.getProductId() + "," +
                        order.getQuantityAt(i)
                    );

                    writer.newLine();
                }
            }
        }
    }

    /**
     * Saves all records used by the application.
     *
     * @param medicine currently registered product
     * @param customers registered customers
     * @param orders registered orders
     * @throws IOException if saving fails
     */
    public static void saveAll(
            Product medicine,
            ArrayList<Customer> customers,
            ArrayList<Order> orders)
            throws IOException {

        saveProducts(medicine);
        saveCustomers(customers);
        saveOrders(orders);
    }
    	
    
    /**
     * Separates a CSV record into individual values.
     *
     * Handles commas and quotation marks inside quoted fields.
     *
     * @param line CSV record to process
     * @return list of values from the record
     */
    private static ArrayList<String> parseCSV(String line) {

        ArrayList<String> values = new ArrayList<String>();

        StringBuilder currentValue = new StringBuilder();

        boolean insideQuotes = false;

        for (int i = 0; i < line.length(); i++) {

            char character = line.charAt(i);

            if (character == '"') {

                // Two quotation marks represent one literal quote.
                if (insideQuotes
                        && i + 1 < line.length()
                        && line.charAt(i + 1) == '"') {

                    currentValue.append('"');
                    i++;

                } else {

                    insideQuotes = !insideQuotes;
                }

            } else if (character == ',' && !insideQuotes) {

                values.add(currentValue.toString());
                currentValue.setLength(0);

            } else {

                currentValue.append(character);
            }
        }

        if (insideQuotes) {
            throw new IllegalArgumentException(
                "CSV record contains an unclosed quotation mark."
            );
        }

        values.add(currentValue.toString());

        return values;
    }
    
    
    
    
}  // End of FileManager class