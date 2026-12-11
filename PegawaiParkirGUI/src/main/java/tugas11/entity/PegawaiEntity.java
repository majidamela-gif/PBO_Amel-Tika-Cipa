package tugas11.entity;

/**
 * Representasi satu baris tabel pegawai.
 */
public class PegawaiEntity {

    private final int id;
    private final String nip;
    private final String nama;
    private final String alamat;
    private final int gol;
    private final String jamDatang;
    private final String jamPulang;

    public PegawaiEntity(int id, String nip, String nama, String alamat, int gol,
            String jamDatang, String jamPulang) {
        this.id = id;
        this.nip = nip;
        this.nama = nama;
        this.alamat = alamat;
        this.gol = gol;
        this.jamDatang = jamDatang;
        this.jamPulang = jamPulang;
    }

    public int getId() { return id; }
    public String getNip() { return nip; }
    public String getNama() { return nama; }
    public String getAlamat() { return alamat; }
    public int getGol() { return gol; }
    public String getJamDatang() { return jamDatang; }
    public String getJamPulang() { return jamPulang; }
}
