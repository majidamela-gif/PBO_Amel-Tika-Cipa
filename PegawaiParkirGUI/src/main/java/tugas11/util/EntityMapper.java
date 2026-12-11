package tugas11.util;

import tugas11.entity.KendaraanEntity;
import tugas11.entity.PegawaiEntity;
import tugas11.model.Kendaraan;
import tugas11.model.Mobil;
import tugas11.model.Motor;
import tugas11.model.Pegawai;
import tugas11.model.Truk;
import tugas11.model.Waktu;

/**
 * Mengubah entity (baris database) menjadi model (objek berlogika) dan sebaliknya.
 * Validasi input terjadi di sini karena constructor model melempar IllegalArgumentException.
 */
public final class EntityMapper {

    private EntityMapper() {
    }

    public static Pegawai toModel(PegawaiEntity e) {
        return new Pegawai(e.getNama(), e.getNip(), e.getGol(), e.getAlamat(),
                Waktu.parse(e.getJamDatang()), Waktu.parse(e.getJamPulang()));
    }

    public static PegawaiEntity toEntity(Pegawai p) {
        return new PegawaiEntity(0, p.getNip(), p.getNama(), p.getAlamat(), p.getGol(),
                p.getDatang().toString(), p.getPulang().toString());
    }

    public static Kendaraan toModel(KendaraanEntity e) {
        Waktu masuk = Waktu.parse(e.getJamMasuk());
        Waktu keluar = Waktu.parse(e.getJamKeluar());
        return switch (e.getJenis()) {
            case "Mobil" -> new Mobil(e.getNomorPolisi(), e.getPengguna(), e.getNama(),
                    e.getNip(), masuk, keluar, e.getDetail());
            case "Truk" -> new Truk(e.getNomorPolisi(), e.getPengguna(), e.getNama(),
                    e.getNip(), masuk, keluar, e.getDetail());
            case "Motor" -> new Motor(e.getNomorPolisi(), e.getPengguna(), e.getNama(),
                    e.getNip(), masuk, keluar, e.getDetail());
            default -> throw new IllegalArgumentException(
                    "Jenis kendaraan tidak dikenal: " + e.getJenis());
        };
    }

    public static KendaraanEntity toEntity(Kendaraan k) {
        return new KendaraanEntity(0, k.getNomorPolisi(), k.getJenis(), k.getPengguna(),
                k.getNama(), k.getNip(), k.getMasuk().toString(), k.getKeluar().toString(),
                k.getDetail());
    }
}
