package inventory.storage;

import inventory.model.Product;

// Contains only the data we need to store
public record ProductData(
        String barcode,
        String name,
        Integer price,
        Integer quantity
) {

    // Convert a product into a format
    public static ProductData fromProduct(Product product) {

        return new ProductData(
                product.getBarcode(),
                product.getName(),
                product.getPrice(),
                product.getQuantity()
        );
    }

    // Rebuild a product from the saved data
    public Product toProduct() {

        if (price == null || quantity == null) {
            throw new IllegalArgumentException(
                    "Hiányzik az ár vagy a mennyiség"
            );
        }

        return new Product(
                barcode,
                name,
                price,
                quantity
        );
    }
}