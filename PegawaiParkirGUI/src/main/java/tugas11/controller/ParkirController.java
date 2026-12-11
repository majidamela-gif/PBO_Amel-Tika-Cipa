package tugas11.controller;

import tugas11.entity.KendaraanEntity;
import tugas11.model.ArrayData;
import tugas11.model.DaftarKendaraan;
import tugas11.model.Kendaraan;
import tugas11.repository.KendaraanRepository;
import tugas11.util.EntityMapper;

public class ParkirController {

    private final DaftarKendaraan daftar = new DaftarKendaraan();
    private final KendaraanRepository repository = new KendaraanRepository();

    public ParkirController() {
        for (KendaraanEntity e : repository.semua()) {
            daftar.tambah(EntityMapper.toModel(e));
        }
    }

    public DaftarKendaraan getDaftar() {
        return daftar;
    }

    public void tambah(String nomorPolisi, String jenis, String pengguna, String nama,
            String nip, String masuk, String keluar, String detail) {
        int nilaiDetail;
        try {
            nilaiDetail = Integer.parseInt(detail.trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Jumlah pintu/roda/tak harus berupa angka.");
        }
        Kendaraan k = EntityMapper.toModel(new KendaraanEntity(0, nomorPolisi, jenis,
                pengguna, nama, nip, masuk, keluar, nilaiDetail));
        if (daftar.isFull()) {
            throw new IllegalStateException(
                    "Array parkir penuh! Maksimal " + ArrayData.KAPASITAS + " data.");
        }
        if (daftar.cariNomorPolisi(k.getNomorPolisi()) >= 0) {
            throw new IllegalArgumentException(
                    "Kendaraan " + k.getNomorPolisi() + " sudah terdaftar.");
        }
        repository.simpan(EntityMapper.toEntity(k));
        daftar.tambah(k);
    }

    public void hapus(String nomorPolisi) {
        int indeks = daftar.cariNomorPolisi(nomorPolisi);
        if (indeks < 0) {
            throw new IllegalArgumentException("Kendaraan " + nomorPolisi + " tidak ditemukan.");
        }
        repository.hapusByNomorPolisi(daftar.get(indeks).getNomorPolisi());
        daftar.hapus(indeks);
    }

    /** Mengembalikan indeks data, atau -1 jika tidak ditemukan. */
    public int cari(String nomorPolisi) {
        return daftar.cariNomorPolisi(nomorPolisi);
    }
}
