package tugas11.model;

import java.util.ArrayList;
import java.util.List;

/** Array of Pegawai: tambah, hapus, cari, urut, dan statistik gaji. */
public class DaftarPegawai extends ArrayData<Pegawai> {

    public int cariNip(String nip) {
        String kunci = nip == null ? "" : nip.trim();
        return cari(p -> p.getNip().equals(kunci));
    }

    public List<Pegawai> urutanInput() {
        List<Pegawai> hasil = new ArrayList<>();
        for (int i = 0; i < size(); i++) {
            hasil.add(get(i));
        }
        return hasil;
    }

    /** Bubble sort pada salinan, jadi urutan input asli tidak berubah. */
    public List<Pegawai> urutanAscending() {
        List<Pegawai> hasil = urutanInput();
        for (int i = 0; i < hasil.size() - 1; i++) {
            for (int j = 0; j < hasil.size() - i - 1; j++) {
                if (hasil.get(j).hitungGajiTotal() > hasil.get(j + 1).hitungGajiTotal()) {
                    Pegawai temp = hasil.get(j);
                    hasil.set(j, hasil.get(j + 1));
                    hasil.set(j + 1, temp);
                }
            }
        }
        return hasil;
    }

    public List<Pegawai> urutanDescending() {
        List<Pegawai> hasil = urutanInput();
        for (int i = 0; i < hasil.size() - 1; i++) {
            for (int j = 0; j < hasil.size() - i - 1; j++) {
                if (hasil.get(j).hitungGajiTotal() < hasil.get(j + 1).hitungGajiTotal()) {
                    Pegawai temp = hasil.get(j);
                    hasil.set(j, hasil.get(j + 1));
                    hasil.set(j + 1, temp);
                }
            }
        }
        return hasil;
    }

    public long hitungRataRata() {
        if (isEmpty()) {
            return 0;
        }
        long total = 0;
        for (int i = 0; i < size(); i++) {
            total += get(i).hitungGajiTotal();
        }
        return Math.round((double) total / size());
    }

    /** Pegawai bergaji tertinggi, atau null jika kosong. */
    public Pegawai getTertinggi() {
        Pegawai hasil = null;
        for (int i = 0; i < size(); i++) {
            if (hasil == null || get(i).hitungGajiTotal() > hasil.hitungGajiTotal()) {
                hasil = get(i);
            }
        }
        return hasil;
    }

    /** Pegawai bergaji terendah, atau null jika kosong. */
    public Pegawai getTerendah() {
        Pegawai hasil = null;
        for (int i = 0; i < size(); i++) {
            if (hasil == null || get(i).hitungGajiTotal() < hasil.hitungGajiTotal()) {
                hasil = get(i);
            }
        }
        return hasil;
    }
}
