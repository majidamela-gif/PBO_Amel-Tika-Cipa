package tugas11.model;

public abstract class Kendaraan {

    public static final String PEGAWAI = "Pegawai";
    public static final String UMUM = "Umum";

    private String nomorPolisi;
    private String pengguna;
    private Person pemilik;
    private String nip;
    private Waktu masuk;
    private Waktu keluar;

    protected Kendaraan(String nomorPolisi, String pengguna, String nama, String nip,
            Waktu masuk, Waktu keluar) {
        if (nomorPolisi == null || nomorPolisi.isBlank()) {
            throw new IllegalArgumentException("Nomor polisi tidak boleh kosong.");
        }
        this.nomorPolisi = nomorPolisi.trim().toUpperCase();
        this.pengguna = PEGAWAI.equals(pengguna) ? PEGAWAI : UMUM;
        if (isPegawai()) {
            if (nip == null || nip.isBlank()) {
                throw new IllegalArgumentException("NIP pegawai tidak boleh kosong.");
            }
            this.pemilik = new Person(nama, "");
            this.nip = nip.trim();
        } else {
            this.pemilik = null;
            this.nip = "";
        }
        this.masuk = masuk;
        this.keluar = keluar;
    }

    public String getNomorPolisi() { return nomorPolisi; }
    public String getPengguna() { return pengguna; }
    public String getNama() { return pemilik == null ? "" : pemilik.getNama(); }
    public String getNip() { return nip; }
    public Waktu getMasuk() { return masuk; }
    public Waktu getKeluar() { return keluar; }

    public boolean isPegawai() {
        return PEGAWAI.equals(pengguna);
    }

    public int hitungLamaDetik() {
        int awal = masuk.konversiDetik();
        int akhir = keluar.konversiDetik();
        if (akhir < awal) {
            akhir += 24 * 3600;
        }
        return akhir - awal;
    }

    public String formatLama() {
        int detik = hitungLamaDetik();
        return (detik / 3600) + "j " + ((detik % 3600) / 60) + "m";
    }

    public int hitungBiaya() {
        return hitungBiaya(hitungLamaDetik(), isPegawai());
    }

    /** Pembulatan ke atas: berapa satuan (jam/hari) yang ditagih. */
    protected static int bulatKeAtas(int detik, int satuanDetik) {
        return (detik + satuanDetik - 1) / satuanDetik;
    }

    public abstract String getJenis();

    /** Jumlah pintu (Mobil), jumlah roda (Truk), atau jenis tak (Motor). */
    public abstract int getDetail();

    /** Teks karakteristik untuk tabel, misalnya "Jumlah pintu: 4". */
    public abstract String getKarakteristik();

    /** Polymorphism: tiap jenis kendaraan punya tarif sendiri. */
    public abstract int hitungBiaya(int lamaDetik, boolean pegawai);
}
