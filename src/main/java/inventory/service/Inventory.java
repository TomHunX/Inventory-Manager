package inventory.service;

import inventory.exception.DuplicateBarcodeException;
import inventory.exception.ProductNotFoundException;
import inventory.model.Product;

import java.util.*;

public class Inventory {

    private final Map<String, Product> products =
            new LinkedHashMap<>();

    // Prevent duplicate barcodes
    public void addProduct(Product product) {

        if (products.containsKey(product.getBarcode())) {
            throw new DuplicateBarcodeException(product.getBarcode());
        }

        products.put(product.getBarcode(), product);
    }

    public void removeProduct(String barcode) {

        if (!products.containsKey(barcode)) {
            throw new ProductNotFoundException(barcode);
        }

        products.remove(barcode);
    }

    // The product may not exist
    public Optional<Product> findByBarcode(String barcode) {
        return Optional.ofNullable(products.get(barcode));
    }

    public void stockIn(String barcode, int amount) {
        Product product = getExisting(barcode);
        product.addStock(amount);
    }

    public void sell(String barcode, int amount) {
        Product product = getExisting(barcode);
        product.removeStock(amount);
    }

    // Return products sorted by name
    public List<Product> listAll() {

        return products.values().stream()
                .sorted(Comparator.comparing(Product::getName))
                .toList();
    }

    // Calculate the total value of the current stock
    public long totalValue() {

        return products.values().stream()
                .mapToLong(p -> (long) p.getPrice() * p.getQuantity())
                .sum();
    }

    // Used when an operation requires an existing product
    private Product getExisting(String barcode) {

        Product product = products.get(barcode);

        if (product == null) {
            throw new ProductNotFoundException(barcode);
        }

        return product;
    }
}