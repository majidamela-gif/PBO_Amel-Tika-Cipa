package tugas12.controller;

import tugas12.entity.KendaraanEntity;
import tugas12.model.ArrayStack;
import tugas12.model.Kendaraan;
import tugas12.model.StackKendaraan;
import tugas12.repository.KendaraanRepository;
import tugas12.util.EntityMapper;

public class ParkirController {

    private final StackKendaraan stack = new StackKendaraan();
    private final KendaraanRepository repository = new KendaraanRepository();

    public ParkirController() {
        for (KendaraanEntity e : repository.semua()) {
            stack.push(EntityMapper.toModel(e));
        }
    }

    public StackKendaraan getStack() {
        return stack;
    }

    public void push(String nomorPolisi, String jenis, String pengguna, String nama,
            String nip, String masuk, String keluar, String detail) {
        int nilaiDetail;
        try {
            nilaiDetail = Integer.parseInt(detail.trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(
                    "Jumlah pintu/roda/tak harus berupa angka.");
        }
        Kendaraan k = EntityMapper.toModel(new KendaraanEntity(0, nomorPolisi, jenis,
                pengguna, nama, nip, masuk, keluar, nilaiDetail));
        if (stack.isFull()) {
            throw new IllegalStateException(
                    "Stack penuh! Maksimal " + ArrayStack.KAPASITAS + " kendaraan.");
        }
        if (stack.cariNomorPolisi(k.getNomorPolisi()) >= 0) {
            throw new IllegalArgumentException(
                    "Kendaraan " + k.getNomorPolisi() + " sudah ada di stack.");
        }
        repository.simpan(EntityMapper.toEntity(k));
        stack.push(k);
    }

    public Kendaraan pop() {
        Kendaraan k = stack.peek();
        repository.hapusTerakhir();
        stack.pop();
        return k;
    }

    public Kendaraan peek() {
        return stack.peek();
    }

    public int cari(String nomorPolisi) {
        return stack.cariNomorPolisi(nomorPolisi);
    }
}
