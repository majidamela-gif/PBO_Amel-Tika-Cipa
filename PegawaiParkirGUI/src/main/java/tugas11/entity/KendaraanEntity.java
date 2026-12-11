package tugas11.entity;

/**
 * Representasi satu baris tabel kendaraan.
 * Kolom detail berisi jumlah pintu (Mobil), jumlah roda (Truk), atau jenis tak (Motor).
 */
public class KendaraanEntity {

    private final int id;
    private final String nomorPolisi;
    private final String jenis;
    private final String pengguna;
    private final String nama;
    private final String nip;
    private final String jamMasuk;
    private final String jamKeluar;
    private final int detail;

    public KendaraanEntity(int id, String nomorPolisi, String jenis, String pengguna,
            String nama, String nip, String jamMasuk, String jamKeluar, int detail) {
        this.id = id;
        this.nomorPolisi = nomorPolisi;
        this.jenis = jenis;
        this.pengguna = pengguna;
        this.nama = nama;
        this.nip = nip;
        this.jamMasuk = jamMasuk;
        this.jamKeluar = jamKeluar;
        this.detail = detail;
    }

    public int getId() { return id; }
    public String getNomorPolisi() { return nomorPolisi; }
    public String getJenis() { return jenis; }
    public String getPengguna() { return pengguna; }
    public String getNama() { return nama; }
    public String getNip() { return nip; }
    public String getJamMasuk() { return jamMasuk; }
    public String getJamKeluar() { return jamKeluar; }
    public int getDetail() { return detail; }
}
