package tugas11.model;

import java.util.function.Predicate;

/**
 * Array of object dengan kapasitas tetap (maksimal 10 data), sama seperti
 * array pada program C++: data ditambah di akhir dan urutan input dipertahankan.
 */
public class ArrayData<T> {

    public static final int KAPASITAS = 10;

    private final Object[] data;
    private int jumlah;

    public ArrayData() {
        this(KAPASITAS);
    }

    public ArrayData(int kapasitas) {
        this.data = new Object[kapasitas];
        this.jumlah = 0;
    }

    public int size() { return jumlah; }
    public boolean isEmpty() { return jumlah == 0; }
    public boolean isFull() { return jumlah == data.length; }

    public void tambah(T item) {
        if (isFull()) {
            throw new IllegalStateException("Array penuh! Maksimal " + data.length + " data.");
        }
        data[jumlah++] = item;
    }

    @SuppressWarnings("unchecked")
    public T get(int indeks) {
        if (indeks < 0 || indeks >= jumlah) {
            throw new IndexOutOfBoundsException("Indeks tidak valid: " + indeks);
        }
        return (T) data[indeks];
    }

    /** Menghapus data pada indeks tertentu, data sesudahnya digeser ke kiri. */
    public T hapus(int indeks) {
        T dihapus = get(indeks);
        for (int i = indeks; i < jumlah - 1; i++) {
            data[i] = data[i + 1];
        }
        data[--jumlah] = null;
        return dihapus;
    }

    /** Mengembalikan indeks data pertama yang cocok, atau -1. */
    public int cari(Predicate<T> kondisi) {
        for (int i = 0; i < jumlah; i++) {
            if (kondisi.test(get(i))) {
                return i;
            }
        }
        return -1;
    }
}
