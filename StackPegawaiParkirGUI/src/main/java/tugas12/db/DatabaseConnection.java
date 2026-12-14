package tugas12.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Mengelola satu koneksi MySQL untuk seluruh aplikasi dan membuat tabel
 * secara otomatis jika belum ada.
 */
public final class DatabaseConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/stackpegawaiparkir"
            + "?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASSWORD = "";   // isi sesuai password MySQL-mu

    private static Connection connection;

    private DatabaseConnection() {
    }

    public static synchronized Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                buatTabel(connection);
            }
            return connection;
        } catch (SQLException ex) {
            throw new DatabaseException("Gagal terhubung ke database: " + ex.getMessage(), ex);
        }
    }

    public static synchronized void tutup() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException ex) {
            throw new DatabaseException("Gagal menutup database: " + ex.getMessage(), ex);
        }
    }

    private static void buatTabel(Connection conn) throws SQLException {
        try (Statement st = conn.createStatement()) {
            st.execute("""
                CREATE TABLE IF NOT EXISTS pegawai (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    nip VARCHAR(30) NOT NULL UNIQUE,
                    nama VARCHAR(100) NOT NULL,
                    alamat VARCHAR(255),
                    gol INT NOT NULL,
                    jam_datang VARCHAR(8) NOT NULL,
                    jam_pulang VARCHAR(8) NOT NULL
                )""");
            st.execute("""
                CREATE TABLE IF NOT EXISTS kendaraan (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    nomor_polisi VARCHAR(20) NOT NULL UNIQUE,
                    jenis VARCHAR(10) NOT NULL,
                    pengguna VARCHAR(10) NOT NULL,
                    nama VARCHAR(100),
                    nip VARCHAR(30),
                    jam_masuk VARCHAR(8) NOT NULL,
                    jam_keluar VARCHAR(8) NOT NULL,
                    detail INT NOT NULL
                )""");
        }
    }
}
