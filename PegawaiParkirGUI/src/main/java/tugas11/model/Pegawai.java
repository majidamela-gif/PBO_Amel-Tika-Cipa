package tugas11.model;

public class Pegawai extends Person {

    private String nip;
    private int gol;
    private Waktu datang;
    private Waktu pulang;

    public Pegawai(String nama, String nip, int gol, String alamat, Waktu datang, Waktu pulang) {
        super(nama, alamat);
        setNip(nip);
        setGol(gol);
        this.datang = datang;
        this.pulang = pulang;
    }

    public String getNip() { return nip; }
    public int getGol() { return gol; }
    public Waktu getDatang() { return datang; }
    public Waktu getPulang() { return pulang; }

    public void setNip(String nip) {
        if (nip == null || nip.isBlank()) {
            throw new IllegalArgumentException("NIP tidak boleh kosong.");
        }
        this.nip = nip.trim();
    }

    public void setGol(int gol) {
        if (gol < 1 || gol > 4) {
            throw new IllegalArgumentException("Golongan harus 1-4.");
        }
        this.gol = gol;
    }

    public int hitungGajiHarian() {
        return switch (gol) {
            case 1 -> 150000;
            case 2 -> 200000;
            case 3 -> 400000;
            case 4 -> 500000;
            default -> 0;
        };
    }

    public int hitungTarifLembur() {
        return switch (gol) {
            case 1 -> 50000;
            case 2 -> 75000;
            case 3 -> 150000;
            case 4 -> 200000;
            default -> 0;
        };
    }

    public Waktu hitungLamaKerja() {
        int totalDatang = datang.konversiDetik();
        int totalPulang = pulang.konversiDetik();
        if (totalPulang < totalDatang) {
            totalPulang += 24 * 3600;
        }
        return Waktu.dariDetik(totalPulang - totalDatang);
    }

    public int hitungJamLembur() {
        int totalDetik = hitungLamaKerja().konversiDetik();
        if (totalDetik < 9 * 3600) {
            return 0;
        }
        return (totalDetik - 8 * 3600) / 3600;
    }

    public int hitungGajiLembur() {
        return hitungJamLembur() * hitungTarifLembur();
    }

    public int hitungGajiTotal() {
        return hitungGajiHarian() + hitungGajiLembur();
    }

    public String hitungStatus() {
        return hitungLamaKerja().konversiDetik() < 8 * 3600 ? "Peringatan" : "OK";
    }
}
