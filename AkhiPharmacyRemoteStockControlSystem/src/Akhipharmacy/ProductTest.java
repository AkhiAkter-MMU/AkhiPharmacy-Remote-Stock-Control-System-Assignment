package Akhipharmacy;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Unit tests for the Product class.
 *
 * These tests check that pharmacy product information
 * is stored correctly and invalid values are rejected.
 *
 * @version 1.0
 */
public class ProductTest {

    /**
     * Checks that a product is created correctly.
     */
    @Test
    public void testProductCreation() {

        Product product = new Product(
            101,
            "Paracetamol 500 mg",
            "Pain Relief",
            2.50,
            100
        );

        assertEquals(101, product.getProductId());
        assertEquals("Paracetamol 500 mg", product.getProductName());
        assertEquals("Pain Relief", product.getCategory());
        assertEquals(2.50, product.getPrice(), 0.001);
        assertEquals(100, product.getQuantity());
    }

    /**
     * Checks that stock quantity can be updated.
     */
    @Test
    public void testUpdateQuantity() {

        Product product = new Product(
            101,
            "Paracetamol 500 mg",
            "Pain Relief",
            2.50,
            100
        );

        product.setQuantity(150);

        assertEquals(150, product.getQuantity());
    }

    /**
     * Checks that negative prices are rejected.
     */
    @Test
    public void testNegativePrice() {

        assertThrows(
            IllegalArgumentException.class,
            () -> new Product(
                101,
                "Paracetamol 500 mg",
                "Pain Relief",
                -5.00,
                100
            )
        );
    }

    /**
     * Checks that negative stock quantities are rejected.
     */
    @Test
    public void testNegativeQuantity() {

        assertThrows(
            IllegalArgumentException.class,
            () -> new Product(
                101,
                "Paracetamol 500 mg",
                "Pain Relief",
                2.50,
                -10
            )
        );
    }

    /**
     * Checks that empty product names are rejected.
     */
    @Test
    public void testEmptyProductName() {

        assertThrows(
            IllegalArgumentException.class,
            () -> new Product(
                101,
                "",
                "Pain Relief",
                2.50,
                100
            )
        );
    }

    /**
     * Checks that invalid product IDs are rejected.
     */
    @Test
    public void testInvalidProductId() {

        assertThrows(
            IllegalArgumentException.class,
            () -> new Product(
                -1,
                "Paracetamol 500 mg",
                "Pain Relief",
                2.50,
                100
            )
        );
    }
}