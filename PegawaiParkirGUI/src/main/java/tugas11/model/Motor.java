package tugas11.model;

public class Motor extends Kendaraan {

    private int jumlahTak;

    public Motor(String nomorPolisi, String pengguna, String nama, String nip,
            Waktu masuk, Waktu keluar, int jumlahTak) {
        super(nomorPolisi, pengguna, nama, nip, masuk, keluar);
        if (jumlahTak != 2 && jumlahTak != 4) {
            throw new IllegalArgumentException("Jenis mesin motor harus 2 atau 4 tak.");
        }
        this.jumlahTak = jumlahTak;
    }

    @Override
    public String getJenis() { return "Motor"; }

    @Override
    public int getDetail() { return jumlahTak; }

    @Override
    public String getKarakteristik() { return "Jenis mesin: " + jumlahTak + "-tak"; }

    @Override
    public int hitungBiaya(int lamaDetik, boolean pegawai) {
        if (pegawai) {
            return bulatKeAtas(lamaDetik, 86400) * 3000;
        }
        return bulatKeAtas(lamaDetik, 3600) * 2000;
    }
}
