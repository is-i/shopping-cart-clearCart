package isi.shoppingCart.entities;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductTest {
    @Test
    void shouldCreateProductWithCorrectData() {
        Product product = new Product(1, "Laptop", 2500000, 5);
        assertEquals(1, product.getId());
        assertEquals("Laptop", product.getName());
        assertEquals(2500000, product.getPrice());
        assertEquals(5, product.getAvailableQuantity());
    }
}

