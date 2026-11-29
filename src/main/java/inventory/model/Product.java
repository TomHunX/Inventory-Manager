package inventory.model;

import inventory.exception.InsufficientStockException;



// A product in the inventory

public class Product {

    private final String barcode;
    private String name;
    private int price;
    private int quantity;

    public Product(String barcode, String name, int price, int quantity) {
        if (barcode == null || barcode.isBlank()) {
            throw new IllegalArgumentException("A vonalkód nem lehet üres!");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Adj nevet a terméknek!");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Az ár nem lehet negatív!");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("A mennyiség nem lehet negatív!");
        }
        this.barcode = barcode;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    // Increases the stock and must be positive
    public void addStock(int amount) {
        if(amount <= 0){

            throw new IllegalArgumentException("Legyen több, mint nulla!");
        }
        quantity += amount;
    }

    // Decreases the stock. Must be positive and exception if there's not enough stock, changes nothing

    public void removeStock(int amount) {
        if(amount <= 0) {

            throw new IllegalArgumentException("A mennyiség legyen nagyobb nullánál!");
        }
        if(amount > quantity) {
            throw new InsufficientStockException(barcode, quantity, amount);
        }
        quantity -= amount;
    }

    // Changes the name
    public void rename(String newName) {
        if (newName == null || newName.isBlank()) {
            throw new IllegalArgumentException("Adj nevet a terméknek!");
        }
        this.name = newName;
    }

    /** Changes the price. must be positive price */
    public void changePrice(int newPrice) {
        if (newPrice < 0) {
            throw new IllegalArgumentException("Az ár nem lehet negatív!");
        }
        this.price = newPrice;
    }

    public String getBarcode() {
        return barcode;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return barcode + " - " + name + " - " + price + " Ft (" + quantity + " db)";
    }
}
