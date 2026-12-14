package tugas12.model;

public class StackPegawai extends ArrayStack<Pegawai> {

    public int cariNip(String nip) {
        String kunci = nip == null ? "" : nip.trim();
        return cari(p -> p.getNip().equals(kunci));
    }

    public long hitungRataRata() {
        if (isEmpty()) {
            return 0;
        }
        long total = 0;
        for (int i = 0; i < size(); i++) {
            total += getDariTop(i).hitungGajiTotal();
        }
        return Math.round((double) total / size());
    }

    /** Pegawai bergaji tertinggi, atau null jika stack kosong. */
    public Pegawai getTertinggi() {
        Pegawai hasil = null;
        for (int i = size() - 1; i >= 0; i--) {
            Pegawai p = getDariTop(i);
            if (hasil == null || p.hitungGajiTotal() > hasil.hitungGajiTotal()) {
                hasil = p;
            }
        }
        return hasil;
    }

    /** Pegawai bergaji terendah, atau null jika stack kosong. */
    public Pegawai getTerendah() {
        Pegawai hasil = null;
        for (int i = size() - 1; i >= 0; i--) {
            Pegawai p = getDariTop(i);
            if (hasil == null || p.hitungGajiTotal() < hasil.hitungGajiTotal()) {
                hasil = p;
            }
        }
        return hasil;
    }
}
