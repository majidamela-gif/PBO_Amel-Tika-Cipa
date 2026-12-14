package tugas12.model;

public class Truk extends Kendaraan {

    private int jumlahRoda;

    public Truk(String nomorPolisi, String pengguna, String nama, String nip,
            Waktu masuk, Waktu keluar, int jumlahRoda) {
        super(nomorPolisi, pengguna, nama, nip, masuk, keluar);
        if (jumlahRoda < 4 || jumlahRoda > 18) {
            throw new IllegalArgumentException("Jumlah roda truk harus 4-18.");
        }
        this.jumlahRoda = jumlahRoda;
    }

    @Override
    public String getJenis() { return "Truk"; }

    @Override
    public int getDetail() { return jumlahRoda; }

    @Override
    public String getKeterangan() { return jumlahRoda + " roda"; }

    @Override
    public int hitungBiaya(int lamaDetik, boolean pegawai) {
        return bulatKeAtas(lamaDetik, 3600) * 5000;
    }
}
