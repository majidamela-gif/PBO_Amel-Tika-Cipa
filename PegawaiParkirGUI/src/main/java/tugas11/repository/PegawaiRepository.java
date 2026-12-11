package tugas11.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import tugas11.db.DatabaseConnection;
import tugas11.db.DatabaseException;
import tugas11.entity.PegawaiEntity;

public class PegawaiRepository {

    public void simpan(PegawaiEntity e) {
        String sql = "INSERT INTO pegawai (nip, nama, alamat, gol, jam_datang, jam_pulang) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, e.getNip());
            ps.setString(2, e.getNama());
            ps.setString(3, e.getAlamat());
            ps.setInt(4, e.getGol());
            ps.setString(5, e.getJamDatang());
            ps.setString(6, e.getJamPulang());
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new DatabaseException("Gagal menyimpan pegawai: " + ex.getMessage(), ex);
        }
    }

    public void hapusByNip(String nip) {
        String sql = "DELETE FROM pegawai WHERE nip = ?";
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nip);
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new DatabaseException("Gagal menghapus pegawai: " + ex.getMessage(), ex);
        }
    }

    /** Urut dari yang terlama ke terbaru, supaya urutan input bisa dipulihkan. */
    public List<PegawaiEntity> semua() {
        List<PegawaiEntity> hasil = new ArrayList<>();
        String sql = "SELECT id, nip, nama, alamat, gol, jam_datang, jam_pulang FROM pegawai ORDER BY id ASC";
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                hasil.add(new PegawaiEntity(rs.getInt("id"), rs.getString("nip"),
                        rs.getString("nama"), rs.getString("alamat"), rs.getInt("gol"),
                        rs.getString("jam_datang"), rs.getString("jam_pulang")));
            }
        } catch (SQLException ex) {
            throw new DatabaseException("Gagal membaca pegawai: " + ex.getMessage(), ex);
        }
        return hasil;
    }
}
