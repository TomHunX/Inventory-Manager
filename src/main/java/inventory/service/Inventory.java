package inventory.service;

import inventory.exception.DuplicateBarcodeException;
import inventory.exception.ProductNotFoundException;
import inventory.model.Product;

import java.util.*;

public class Inventory {

    private final Map<String, Product> products = new LinkedHashMap<>();

    // Adds a new product. If the barcode is already used
    public void addProduct(Product product) {
        if (products.containsKey(product.getBarcode())) {
            throw new DuplicateBarcodeException(product.getBarcode());
        }
        products.put(product.getBarcode(), product);

    }

    // Removes a product. If there is no such barcode
    public void removeProduct(String barcode) {
        if (!products.containsKey(barcode)) {
            throw new ProductNotFoundException(barcode);
        }

        products.remove(barcode);
    }

    // Finds a product by barcode
    public Optional<Product> findByBarcode(String barcode) {

        return Optional.ofNullable(products.get(barcode));

    }

    // Increases the stock of a product. Exception if it doesn't exist
    public void stockIn(String barcode, int amount) {
        Product product = getExisting(barcode);
        product.addStock(amount);

    }

    // Selling pieces of a product.

    public void sell(String barcode, int amount) {
        Product product = getExisting(barcode);
        product.removeStock(amount);
    }

    // All products, sorted by name
    public List<Product> listAll() {
        return products.values().stream()
                .sorted(Comparator.comparing(Product::getName))
                .toList();
    }

    // Total value of the stock: the sum of price * quantity for every product
    public long totalValue() {
        return products.values().stream()
                .mapToLong(p -> (long) p.getPrice() * p.getQuantity())
                .sum();
    }

    private Product getExisting(String barcode) {
        // return the product
        Product product = products.get(barcode);
        if (product == null) {
            throw new ProductNotFoundException(barcode);
        }
        return product;
    }
}
