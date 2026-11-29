package inventory.exception;

public class DuplicateBarcodeException extends RuntimeException {

    public DuplicateBarcodeException(String barcode) {
        super("Termék:  " + barcode + " már létezik");
    }
}
