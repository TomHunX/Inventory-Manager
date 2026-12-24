package inventory;

import inventory.menu.ConsoleMenu;
import inventory.service.Inventory;
import inventory.storage.InventoryStorage;

import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;

import java.nio.file.Path;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Inventory inventory = new Inventory();

        // Set up Jackson for JSON conversion
        ObjectMapper mapper = JsonMapper.builder().build();

        // Store inventory data in a local JSON file
        InventoryStorage storage = new InventoryStorage(
                Path.of("inventory.json"),
                mapper
        );

        // The scanner is closed automatically when the menu exits
        try (Scanner scanner = new Scanner(System.in)) {

            ConsoleMenu menu = new ConsoleMenu(
                    inventory,
                    scanner,
                    storage
            );

            menu.run();
        }
    }
}