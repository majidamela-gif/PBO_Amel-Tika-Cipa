package tugas11.model;

public class Waktu {

    private int jam;
    private int menit;
    private int detik;

    public Waktu() {
        this(0, 0, 0);
    }

    public Waktu(int jam, int menit, int detik) {
        setWaktu(jam, menit, detik);
    }

    public int getJam() { return jam; }
    public int getMenit() { return menit; }
    public int getDetik() { return detik; }

    public void setJam(int jam) {
        if (jam < 0 || jam >= 24) {
            throw new IllegalArgumentException("Jam harus 0-23.");
        }
        this.jam = jam;
    }

    public void setMenit(int menit) {
        if (menit < 0 || menit >= 60) {
            throw new IllegalArgumentException("Menit harus 0-59.");
        }
        this.menit = menit;
    }

    public void setDetik(int detik) {
        if (detik < 0 || detik >= 60) {
            throw new IllegalArgumentException("Detik harus 0-59.");
        }
        this.detik = detik;
    }

    public final void setWaktu(int jam, int menit, int detik) {
        setJam(jam);
        setMenit(menit);
        setDetik(detik);
    }

    public int konversiDetik() {
        return jam * 3600 + menit * 60 + detik;
    }

    public static Waktu dariDetik(int totalDetik) {
        return new Waktu(totalDetik / 3600, (totalDetik % 3600) / 60, totalDetik % 60);
    }

    /** Membaca teks berformat HH:mm:ss. */
    public static Waktu parse(String teks) {
        String pesan = "Format waktu harus HH:mm:ss (contoh 08:30:00).";
        if (teks == null) {
            throw new IllegalArgumentException(pesan);
        }
        String[] bagian = teks.trim().split(":");
        if (bagian.length != 3) {
            throw new IllegalArgumentException(pesan);
        }
        try {
            return new Waktu(Integer.parseInt(bagian[0]), Integer.parseInt(bagian[1]),
                    Integer.parseInt(bagian[2]));
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(pesan);
        }
    }

    @Override
    public String toString() {
        return String.format("%02d:%02d:%02d", jam, menit, detik);
    }
}
