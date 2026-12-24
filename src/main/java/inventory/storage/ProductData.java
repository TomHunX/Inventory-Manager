package inventory.storage;

import inventory.model.Product;

// Contains only the data we need to store
public record ProductData(
        String barcode,
        String name,
        Integer price,
        Integer quantity
) {

    // Convert a product into a format we can save
    public static ProductData fromProduct(Product product) {

        return new ProductData(
                product.getBarcode(),
                product.getName(),
                product.getPrice(),
                product.getQuantity()
        );
    }
}