package tugas11.model;

/** Array of Kendaraan (Mobil, Truk, Motor) untuk laporan parkir. */
public class DaftarKendaraan extends ArrayData<Kendaraan> {

    public int cariNomorPolisi(String nomor) {
        String kunci = nomor == null ? "" : nomor.trim();
        return cari(k -> k.getNomorPolisi().equalsIgnoreCase(kunci));
    }

    public long hitungTotalPendapatan() {
        long total = 0;
        for (int i = 0; i < size(); i++) {
            total += get(i).hitungBiaya();
        }
        return total;
    }
}
