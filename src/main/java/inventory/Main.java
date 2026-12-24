package inventory;

import inventory.menu.ConsoleMenu;
import inventory.service.Inventory;
import inventory.storage.InventoryStorage;

import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ObjectMapper mapper = JsonMapper.builder().build();

        InventoryStorage storage = new InventoryStorage(
                Path.of("inventory.json"),
                mapper
        );

        try (Scanner scanner = new Scanner(System.in)) {

            // Restore the inventory before opening the menu
            Inventory inventory = storage.load();

            ConsoleMenu menu = new ConsoleMenu(
                    inventory,
                    scanner,
                    storage
            );

            menu.run();

        } catch (IOException e) {

            System.err.println(
                    "Betöltési hiba: " + e.getMessage()
            );
        }
    }
}