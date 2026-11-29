package inventory.exception;

public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(String barcode) {
        super("Nem található termék " + barcode);
    }
}
