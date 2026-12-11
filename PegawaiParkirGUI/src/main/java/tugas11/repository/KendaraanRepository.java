package tugas11.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import tugas11.db.DatabaseConnection;
import tugas11.db.DatabaseException;
import tugas11.entity.KendaraanEntity;

public class KendaraanRepository {

    public void simpan(KendaraanEntity e) {
        String sql = "INSERT INTO kendaraan (nomor_polisi, jenis, pengguna, nama, nip, "
                + "jam_masuk, jam_keluar, detail) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, e.getNomorPolisi());
            ps.setString(2, e.getJenis());
            ps.setString(3, e.getPengguna());
            ps.setString(4, e.getNama());
            ps.setString(5, e.getNip());
            ps.setString(6, e.getJamMasuk());
            ps.setString(7, e.getJamKeluar());
            ps.setInt(8, e.getDetail());
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new DatabaseException("Gagal menyimpan kendaraan: " + ex.getMessage(), ex);
        }
    }

    public void hapusByNomorPolisi(String nomorPolisi) {
        String sql = "DELETE FROM kendaraan WHERE nomor_polisi = ?";
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nomorPolisi);
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new DatabaseException("Gagal menghapus kendaraan: " + ex.getMessage(), ex);
        }
    }

    public List<KendaraanEntity> semua() {
        List<KendaraanEntity> hasil = new ArrayList<>();
        String sql = "SELECT id, nomor_polisi, jenis, pengguna, nama, nip, jam_masuk, "
                + "jam_keluar, detail FROM kendaraan ORDER BY id ASC";
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                hasil.add(new KendaraanEntity(rs.getInt("id"), rs.getString("nomor_polisi"),
                        rs.getString("jenis"), rs.getString("pengguna"), rs.getString("nama"),
                        rs.getString("nip"), rs.getString("jam_masuk"),
                        rs.getString("jam_keluar"), rs.getInt("detail")));
            }
        } catch (SQLException ex) {
            throw new DatabaseException("Gagal membaca kendaraan: " + ex.getMessage(), ex);
        }
        return hasil;
    }
}
