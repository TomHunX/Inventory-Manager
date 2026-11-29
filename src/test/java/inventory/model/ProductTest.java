package inventory.model;

import inventory.exception.InsufficientStockException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductTest {

    @Test
    void addStockIncreasesQuantity() {
        Product product = new Product("123", "Tej", 250, 5);
        product.addStock(3);
        assertEquals(8, product.getQuantity());

    }

    @Test
    void removeStockDecreasesQuantity() {
        Product product = new Product("123", "Tej", 250, 5);
        product.removeStock(3);
        assertEquals(2, product.getQuantity());
    }

    // Exception when Quantity < amount
    @Test
    void removeStockThrowsException(){
        Product product = new Product("123", "Tej", 250, 5);
        assertThrows(InsufficientStockException.class, () -> product.removeStock(8));
        assertEquals(5,product.getQuantity());
    }


}