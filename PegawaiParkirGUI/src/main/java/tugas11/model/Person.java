package tugas11.model;

public class Person {

    private String nama;
    private String alamat;

    public Person(String nama, String alamat) {
        setNama(nama);
        this.alamat = alamat == null ? "" : alamat;
    }

    public String getNama() { return nama; }
    public String getAlamat() { return alamat; }

    public void setNama(String nama) {
        if (nama == null || nama.isBlank()) {
            throw new IllegalArgumentException("Nama tidak boleh kosong.");
        }
        this.nama = nama.trim();
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat == null ? "" : alamat;
    }
}
