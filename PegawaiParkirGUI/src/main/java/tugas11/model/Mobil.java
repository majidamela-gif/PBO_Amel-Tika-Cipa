package tugas11.model;

public class Mobil extends Kendaraan {

    private int jumlahPintu;

    public Mobil(String nomorPolisi, String pengguna, String nama, String nip,
            Waktu masuk, Waktu keluar, int jumlahPintu) {
        super(nomorPolisi, pengguna, nama, nip, masuk, keluar);
        if (jumlahPintu < 2 || jumlahPintu > 6) {
            throw new IllegalArgumentException("Jumlah pintu mobil harus 2-6.");
        }
        this.jumlahPintu = jumlahPintu;
    }

    @Override
    public String getJenis() { return "Mobil"; }

    @Override
    public int getDetail() { return jumlahPintu; }

    @Override
    public String getKarakteristik() { return "Jumlah pintu: " + jumlahPintu; }

    @Override
    public int hitungBiaya(int lamaDetik, boolean pegawai) {
        if (pegawai) {
            return bulatKeAtas(lamaDetik, 86400) * 6000;
        }
        return bulatKeAtas(lamaDetik, 3600) * 3000;
    }
}
