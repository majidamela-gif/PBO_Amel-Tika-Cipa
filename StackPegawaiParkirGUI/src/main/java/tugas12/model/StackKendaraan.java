package tugas12.model;

public class StackKendaraan extends ArrayStack<Kendaraan> {

    public int cariNomorPolisi(String nomor) {
        String kunci = nomor == null ? "" : nomor.trim();
        return cari(k -> k.getNomorPolisi().equalsIgnoreCase(kunci));
    }

    public long hitungTotalPendapatan() {
        long total = 0;
        for (int i = 0; i < size(); i++) {
            total += getDariTop(i).hitungBiaya();
        }
        return total;
    }
}
