package tugas12.controller;

import tugas12.entity.PegawaiEntity;
import tugas12.model.ArrayStack;
import tugas12.model.Pegawai;
import tugas12.model.StackPegawai;
import tugas12.repository.PegawaiRepository;
import tugas12.util.EntityMapper;

/**
 * Penghubung antara tampilan (view), stack di memori, dan database.
 * Setiap perubahan stack selalu dicerminkan ke database.
 */
public class PegawaiController {

    private final StackPegawai stack = new StackPegawai();
    private final PegawaiRepository repository = new PegawaiRepository();

    /** Memuat ulang isi stack dari database (urutan lama -> baru). */
    public PegawaiController() {
        for (PegawaiEntity e : repository.semua()) {
            stack.push(EntityMapper.toModel(e));
        }
    }

    public StackPegawai getStack() {
        return stack;
    }

    public void push(String nip, String nama, String alamat, int gol, String datang, String pulang) {
        Pegawai p = EntityMapper.toModel(
                new PegawaiEntity(0, nip, nama, alamat, gol, datang, pulang));
        if (stack.isFull()) {
            throw new IllegalStateException(
                    "Stack penuh! Maksimal " + ArrayStack.KAPASITAS + " pegawai.");
        }
        if (stack.cariNip(p.getNip()) >= 0) {
            throw new IllegalArgumentException("NIP " + p.getNip() + " sudah ada di stack.");
        }
        repository.simpan(EntityMapper.toEntity(p));
        stack.push(p);
    }

    public Pegawai pop() {
        Pegawai p = stack.peek();
        repository.hapusTerakhir();
        stack.pop();
        return p;
    }

    public Pegawai peek() {
        return stack.peek();
    }

    /** Mengembalikan indeks dari TOP, atau -1 jika tidak ditemukan. */
    public int cari(String nip) {
        return stack.cariNip(nip);
    }
}
