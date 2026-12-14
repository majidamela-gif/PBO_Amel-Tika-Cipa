package tugas12.model;

import java.util.function.Predicate;

/**
 * Stack (LIFO) berbasis array dengan kapasitas tetap.
 * Pengganti Queue pada program awal: enqueue -> push, dequeue -> pop, lihat front -> peek.
 */
public class ArrayStack<T> {

    public static final int KAPASITAS = 10;

    private final Object[] data;
    private int jumlah;

    public ArrayStack() {
        this(KAPASITAS);
    }

    public ArrayStack(int kapasitas) {
        this.data = new Object[kapasitas];
        this.jumlah = 0;
    }

    public int size() { return jumlah; }
    public boolean isEmpty() { return jumlah == 0; }
    public boolean isFull() { return jumlah == data.length; }

    public void push(T item) {
        if (isFull()) {
            throw new IllegalStateException("Stack penuh! Maksimal " + data.length + " data.");
        }
        data[jumlah++] = item;
    }

    @SuppressWarnings("unchecked")
    public T pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack kosong! Tidak ada data yang bisa dihapus.");
        }
        T item = (T) data[--jumlah];
        data[jumlah] = null;
        return item;
    }

    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack kosong!");
        }
        return getDariTop(0);
    }

    /** Indeks 0 = TOP (data terakhir di-push), size()-1 = dasar stack. */
    @SuppressWarnings("unchecked")
    public T getDariTop(int indeks) {
        return (T) data[jumlah - 1 - indeks];
    }

    /** Mengembalikan indeks dari TOP untuk data pertama yang cocok, atau -1. */
    public int cari(Predicate<T> kondisi) {
        for (int i = 0; i < jumlah; i++) {
            if (kondisi.test(getDariTop(i))) {
                return i;
            }
        }
        return -1;
    }
}
