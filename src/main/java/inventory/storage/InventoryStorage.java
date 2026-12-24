package inventory.storage;

import inventory.service.Inventory;

import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class InventoryStorage {

    private final Path filePath;
    private final ObjectMapper mapper;

    public InventoryStorage(Path filePath, ObjectMapper mapper) {
        this.filePath = filePath;
        this.mapper = mapper;
    }

    public void save(Inventory inventory) throws IOException {

        // Prepare the products for saving
        List<ProductData> products = inventory.listAll()
                .stream()
                .map(ProductData::fromProduct)
                .toList();

        try {

            // Convert the products to readable JSON
            String json = mapper
                    .writerWithDefaultPrettyPrinter()
                    .writeValueAsString(products);

            // Create the file or overwrite the previous save
            Files.writeString(filePath, json);

        } catch (JacksonException e) {

            // Keep the original error for easier debugging
            throw new IOException(
                    "Failed to serialize inventory", e
            );
        }
    }
}