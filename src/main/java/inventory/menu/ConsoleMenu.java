package inventory.menu;

import inventory.model.Product;
import inventory.service.Inventory;
import inventory.storage.InventoryStorage;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class ConsoleMenu {

    private final Inventory inventory;
    private final Scanner scanner;
    private final InventoryStorage storage;

    public ConsoleMenu(
            Inventory inventory,
            Scanner scanner,
            InventoryStorage storage
    ) {
        this.inventory = inventory;
        this.scanner = scanner;
        this.storage = storage;
    }

    public void run() {

        boolean running = true;

        // Keep the menu running until the user exits
        while (running) {

            printMenu();

            int choice = readInt("Válassz: ");

            try {

                switch (choice) {

                    case 1 -> {
                        handleAddProduct();
                        saveChanges();
                    }
                    case 2 -> {
                        handleRemoveProduct();
                        saveChanges();
                    }
                    case 3 -> {
                        handleStockIn();
                        saveChanges();
                    }
                    case 4 -> {
                        handleSell();
                        saveChanges();
                    }
                    case 5 -> handleListAll();
                    case 6 -> handleFindByBarcode();

                    case 7 -> {

                        // Only exit if saving was successful
                        handleSaveAndExit();
                        running = false;
                    }

                    default -> System.out.println(
                            "Érvénytelen. Válassz mást!"
                    );
                }

            } catch (IOException e) {

                System.out.println(
                        "Mentési hiba: " + e.getMessage()
                );

            } catch (RuntimeException e) {

                System.out.println(
                        "Hiba: " + e.getMessage()
                );
            }
        }
    }

    private void printMenu() {

        System.out.println();
        System.out.println("1. Termék hozzáadása");
        System.out.println("2. Termék törlése");
        System.out.println("3. Termék darabszám növelése");
        System.out.println("4. Eladás");
        System.out.println("5. Termékek kilistázása");
        System.out.println("6. Keresés kód alapján");
        System.out.println("7. Mentés és kilépés");
    }

    private void handleAddProduct() {

        String barcode = readLine("Vonalkód: ");

        // Make sure the barcode contains only digits
        if (!barcode.matches("\\d+")) {
            throw new IllegalArgumentException(
                    "A vonalkód csak számjegyekből állhat!"
            );
        }

        String name = readLine("Név: ");
        int price = readInt("Ár: ");
        int quantity = readInt("Mennyiség: ");

        Product product = new Product(
                barcode, name, price, quantity
        );

        inventory.addProduct(product);

        System.out.println("Termék hozzáadva: " + product);
    }

    private void handleRemoveProduct() {

        String barcode = readLine("Vonalkód: ");

        inventory.removeProduct(barcode);

        System.out.println("Termék törölve: " + barcode);
    }

    private void handleStockIn() {

        String barcode = readLine("Vonalkód: ");
        int amount = readInt("Mennyiség: ");

        inventory.stockIn(barcode, amount);

        System.out.println("Termék darabszáma növelve!");
    }

    private void handleSell() {

        String barcode = readLine("Vonalkód: ");
        int amount = readInt("Mennyiség: ");

        inventory.sell(barcode, amount);

        System.out.println(
                "Eladva: " + barcode + " - " + amount + " db"
        );
    }

    private void handleListAll() {

        List<Product> all = inventory.listAll();

        if (all.isEmpty()) {
            System.out.println("A raktár üres!");
            return;
        }

        for (Product product : all) {
            System.out.println(product);
        }

        System.out.println(
                "Készletérték: " + inventory.totalValue() + " Ft"
        );
    }

    private void handleFindByBarcode() {

        String barcode = readLine("Vonalkód: ");

        Optional<Product> found =
                inventory.findByBarcode(barcode);

        if (found.isPresent()) {
            System.out.println(found.get());
        } else {
            System.out.println("Nincs ilyen termék!");
        }
    }

    // Save the current inventory before closing the application
    private void handleSaveAndExit() throws IOException {

        storage.save(inventory);

        System.out.println("Sikeres mentés!");
        System.out.println("Kilépve!");
    }

    // Ask again if the user enters an empty value
    private String readLine(String prompt) {

        while (true) {

            System.out.print(prompt);

            String line = scanner.nextLine().trim();

            if (!line.isEmpty()) {
                return line;
            }
        }
    }

    // Keep asking until the user enters a valid integer
    private int readInt(String prompt) {

        while (true) {

            String line = readLine(prompt);

            try {
                return Integer.parseInt(line);

            } catch (NumberFormatException e) {
                System.out.println("Számot írj be!");
            }
        }
    }
    private void saveChanges()throws IOException {
        storage.save(inventory);
        System.out.println("Változás mentve!");
    }


}