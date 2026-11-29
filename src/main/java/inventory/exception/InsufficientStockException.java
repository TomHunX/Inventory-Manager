package inventory.exception;

public class InsufficientStockException extends RuntimeException {

    public InsufficientStockException(String barcode, int available, int requested) {
        super("Ebből a Termékből: " + barcode  + " csak ennyi elérhető: " + available);
    }
}
