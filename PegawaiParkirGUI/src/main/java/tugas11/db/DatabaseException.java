package tugas11.db;

/**
 * Dilempar saat terjadi kesalahan akses database.
 */
public class DatabaseException extends RuntimeException {

    public DatabaseException(String message, Throwable cause) {
        super(message, cause);
    }
}
