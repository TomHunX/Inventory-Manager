package inventory.storage;

import inventory.exception.DuplicateBarcodeException;
import inventory.service.Inventory;

import tools.jackson.core.JacksonException;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.NoSuchFileException;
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

            String json = mapper
                    .writerWithDefaultPrettyPrinter()
                    .writeValueAsString(products);

            Files.writeString(filePath, json);

        } catch (JacksonException e) {
            throw new IOException(
                    "Hiba mentéskor!", e
            );
        }
    }

    public Inventory load() throws IOException {

        Inventory inventory = new Inventory();

        String json;

        try {
            json = Files.readString(filePath);

        } catch (NoSuchFileException e) {


            return inventory;
        }

        try {

            // Convert the saved JSON back into product data
            List<ProductData> products = mapper.readValue(
                    json,
                    new TypeReference<List<ProductData>>() {}
            );

            if (products == null) {
                throw new IllegalArgumentException(
                        "Nem lehet null a raktár!"
                );
            }

            // Use the existing inventory rules when loading products
            for (ProductData data : products) {

                if (data == null) {
                    throw new IllegalArgumentException(
                            "Nem lehet null a termék!"
                    );
                }

                inventory.addProduct(data.toProduct());
            }

            return inventory;

        } catch (JacksonException |
                 IllegalArgumentException |
                 DuplicateBarcodeException e) {

            throw new IOException(
                    "Hiba betöltéskor!", e
            );
        }
    }
}