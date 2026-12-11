package tugas11.controller;

import java.util.List;
import tugas11.entity.PegawaiEntity;
import tugas11.model.ArrayData;
import tugas11.model.DaftarPegawai;
import tugas11.model.Pegawai;
import tugas11.repository.PegawaiRepository;
import tugas11.util.EntityMapper;

/**
 * Penghubung antara tampilan, array di memori, dan database.
 * Setiap perubahan array selalu dicerminkan ke database.
 */
public class PegawaiController {

    public enum Urutan { INPUT, ASCENDING, DESCENDING }

    private final DaftarPegawai daftar = new DaftarPegawai();
    private final PegawaiRepository repository = new PegawaiRepository();

    /** Memuat ulang isi array dari database sesuai urutan input. */
    public PegawaiController() {
        for (PegawaiEntity e : repository.semua()) {
            daftar.tambah(EntityMapper.toModel(e));
        }
    }

    public DaftarPegawai getDaftar() {
        return daftar;
    }

    public void tambah(String nip, String nama, String alamat, int gol, String datang, String pulang) {
        Pegawai p = EntityMapper.toModel(
                new PegawaiEntity(0, nip, nama, alamat, gol, datang, pulang));
        if (daftar.isFull()) {
            throw new IllegalStateException(
                    "Array pegawai penuh! Maksimal " + ArrayData.KAPASITAS + " data.");
        }
        if (daftar.cariNip(p.getNip()) >= 0) {
            throw new IllegalArgumentException("NIP " + p.getNip() + " sudah terdaftar.");
        }
        repository.simpan(EntityMapper.toEntity(p));
        daftar.tambah(p);
    }

    public void hapus(String nip) {
        int indeks = daftar.cariNip(nip);
        if (indeks < 0) {
            throw new IllegalArgumentException("Pegawai dengan NIP " + nip + " tidak ditemukan.");
        }
        repository.hapusByNip(daftar.get(indeks).getNip());
        daftar.hapus(indeks);
    }

    public List<Pegawai> getTampil(Urutan urutan) {
        return switch (urutan) {
            case ASCENDING -> daftar.urutanAscending();
            case DESCENDING -> daftar.urutanDescending();
            default -> daftar.urutanInput();
        };
    }
}
