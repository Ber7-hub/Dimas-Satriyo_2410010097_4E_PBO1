// Custom Exception - digunakan untuk Error Handling
// Dilempar ketika stok sparepart yang diminta tidak cukup
public class StokTidakCukupException extends Exception {
    public StokTidakCukupException(String message) {
        super(message);
    }
}
