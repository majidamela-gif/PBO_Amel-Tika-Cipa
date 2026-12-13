/*
Nama Program : Program Gaji dan Parkir menggunakan Stack
Anggota      : - Amela Dzakiah Majid (140810250051)
               - Atika Shafira (140810250093)
               - Syifa Dwi Amirah (140810250012)
Tanggal Buat : 11 Desember 2026
Deskripsi    : Program OOP untuk menghitung gaji harian dan lembur pegawai serta biaya parkir kendaraan
               menggunakan inheritance dan polymorphism. Data dikelola dalam Array of Object berbasis
               Stack dengan operasi push, pop, tampilkan, lihat top, dan searching.
*/

import java.util.Scanner;

class Waktu {
    private int jam;
    private int menit;
    private int detik;

    public Waktu() {
        this(0, 0, 0);
    }

    public Waktu(int jam, int menit, int detik) {
        setWaktu(jam, menit, detik);
    }

    public int getJam() {
        return jam;
    }

    public int getMenit() {
        return menit;
    }

    public int getDetik() {
        return detik;
    }

    public void setJam(int jam) {
        if (jam >= 0 && jam < 24)
            this.jam = jam;
        else {
            this.jam = 0;
            System.out.println("Jam harus 0-23.");
        }
    }

    public void setMenit(int menit) {
        if (menit >= 0 && menit < 60)
            this.menit = menit;
        else {
            this.menit = 0;
            System.out.println("Menit harus 0-59.");
        }
    }

    public void setDetik(int detik) {
        if (detik >= 0 && detik < 60)
            this.detik = detik;
        else {
            this.detik = 0;
            System.out.println("Detik harus 0-59.");
        }
    }

    public void setWaktu(int jam, int menit, int detik) {
        setJam(jam);
        setMenit(menit);
        setDetik(detik);
    }

    public void inputWaktu(Scanner input) {
        int jam, menit, detik;
        do {
            System.out.print("Masukkan Jam (0-23): ");
            jam = Menu.inputAngka(input);
            if (jam < 0 || jam >= 24)
                System.out.println("Jam harus 0-23.");
        } while (jam < 0 || jam >= 24);

        do {
            System.out.print("Masukkan Menit (0-59): ");
            menit = Menu.inputAngka(input);
            if (menit < 0 || menit >= 60)
                System.out.println("Menit harus 0-59.");
        } while (menit < 0 || menit >= 60);

        do {
            System.out.print("Masukkan Detik (0-59): ");
            detik = Menu.inputAngka(input);
            if (detik < 0 || detik >= 60)
                System.out.println("Detik harus 0-59.");
        } while (detik < 0 || detik >= 60);

        setWaktu(jam, menit, detik);
    }

    public int konvertDetik() {
        return jam * 3600 + menit * 60 + detik;
    }
}

class Person {
    protected String nama;
    protected String alamat;

    public Person() {
        this("", "");
    }

    public Person(String nama, String alamat) {
        this.nama = nama;
        this.alamat = alamat;
    }

    public String getNama() {
        return nama;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public void setPerson(String nama, String alamat) {
        this.nama = nama;
        this.alamat = alamat;
    }

    public void inputPerson(Scanner input) {
        System.out.print("Masukkan nama: ");
        nama = input.nextLine();
        System.out.print("Masukkan alamat: ");
        alamat = input.nextLine();
    }

    public void cetakPerson() {
        System.out.println("Nama   : " + nama);
        System.out.println("Alamat : " + alamat);
    }
}

class Pegawai extends Person {
    private String NIP;
    private int gol;

    public Pegawai() {
        this("", "", 0, "");
    }

    public Pegawai(String nama, String NIP, int gol, String alamat) {
        super(nama, alamat);
        this.NIP = NIP;
        this.gol = gol;
    }

    public String getNIP() {
        return NIP;
    }

    public int getGol() {
        return gol;
    }

    public void setNIP(String NIP) {
        this.NIP = NIP;
    }

    public void setGol(int gol) {
        this.gol = gol;
    }

    public void setPegawai(String nama, String NIP, int gol, String alamat) {
        setPerson(nama, alamat);
        this.NIP = NIP;
        this.gol = gol;
    }

    public void inputPegawai(Scanner input) {
        System.out.print("Masukkan NIP pegawai: ");
        NIP = input.nextLine();
        System.out.print("Masukkan nama pegawai: ");
        setNama(input.nextLine());
        System.out.print("Masukkan alamat pegawai: ");
        setAlamat(input.nextLine());

        do {
            System.out.print("Masukkan golongan: ");
            gol = Menu.inputAngka(input);
            if (gol < 1 || gol > 4) {
                System.out.println("Golongan tidak valid.");
                System.out.println("Silahkan pilih golongan dengan rentang 1-4!\n");
            }
        } while (gol < 1 || gol > 4);
    }

    public int hitungGajiHarian() {
        if (gol == 1)
            return 150000;
        else if (gol == 2)
            return 200000;
        else if (gol == 3)
            return 400000;
        else if (gol == 4)
            return 500000;
        return 0;
    }

    public int hitungLembur() {
        if (gol == 1)
            return 50000;
        else if (gol == 2)
            return 75000;
        else if (gol == 3)
            return 150000;
        else if (gol == 4)
            return 200000;
        return 0;
    }

    public Waktu hitungLamaKerja(Waktu datang, Waktu pulang) {
        int totalDatang = datang.konvertDetik();
        int totalPulang = pulang.konvertDetik();
        if (totalPulang < totalDatang)
            totalPulang += 24 * 3600;

        int selisih = totalPulang - totalDatang;
        return new Waktu(selisih / 3600, (selisih % 3600) / 60, selisih % 60);
    }

    public int hitungJamLembur(Waktu datang, Waktu pulang) {
        Waktu lama = hitungLamaKerja(datang, pulang);
        int totalDetik = lama.konvertDetik();
        if (totalDetik < 9 * 3600)
            return 0;
        int detikLembur = totalDetik - 8 * 3600;
        return detikLembur / 3600;
    }

    public int hitungGajiLembur(Waktu datang, Waktu pulang) {
        return hitungJamLembur(datang, pulang) * hitungLembur();
    }

    public int hitungGajiTotal(Waktu datang, Waktu pulang) {
        return hitungGajiHarian() + hitungGajiLembur(datang, pulang);
    }

    public String hitungStatus(Waktu datang, Waktu pulang) {
        Waktu lama = hitungLamaKerja(datang, pulang);
        if (lama.konvertDetik() < 8 * 3600)
            return "peringatan";
        return "ok";
    }

    public String formatRibuan(int angka) {
        return String.format("%,d", angka).replace(',', '.');
    }

    public String formatWaktu(Waktu waktu) {
        return String.format("%02d:%02d:%02d", waktu.getJam(), waktu.getMenit(), waktu.getDetik());
    }

    public void cetakPegawai(Waktu datang, Waktu pulang, int no) {
        Waktu lamaKerja = hitungLamaKerja(datang, pulang);
        System.out.printf("%-4d%-10s%-14s%-20s%-5d%-10s%-10s%-10s%-12d%-15s%-12s%-15s%-12s%n",
                no, getNIP(), getNama(), getAlamat(), getGol(),
                formatWaktu(datang), formatWaktu(pulang), formatWaktu(lamaKerja),
                hitungJamLembur(datang, pulang), formatRibuan(hitungGajiHarian()),
                formatRibuan(hitungGajiLembur(datang, pulang)),
                formatRibuan(hitungGajiTotal(datang, pulang)),
                hitungStatus(datang, pulang));
    }
}

class StackPegawai {
    private Pegawai[] data = new Pegawai[10];
    private Waktu[] waktuDatang = new Waktu[10];
    private Waktu[] waktuPulang = new Waktu[10];
    private int jumlah;

    public int getJumlah() {
        return jumlah;
    }

    public boolean kosong() {
        return jumlah == 0;
    }

    public Pegawai getPegawai(int index) {
        return data[index];
    }

    public Waktu getWaktuDatang(int index) {
        return waktuDatang[index];
    }

    public Waktu getWaktuPulang(int index) {
        return waktuPulang[index];
    }

    public void push(Pegawai pegawai, Waktu datang, Waktu pulang) {
        if (jumlah >= 10) {
            System.out.println("Stack pegawai penuh!");
            return;
        }
        data[jumlah] = pegawai;
        waktuDatang[jumlah] = datang;
        waktuPulang[jumlah] = pulang;
        jumlah++;
        System.out.println("Data pegawai berhasil ditambahkan ke stack.");
    }

    public void pop() {
        if (kosong()) {
            System.out.println("Stack pegawai kosong! Tidak ada data yang bisa dihapus.");
            return;
        }
        System.out.println("Pegawai yang dikeluarkan dari stack: "
                + data[jumlah - 1].getNama() + " (NIP: " + data[jumlah - 1].getNIP() + ")");
        jumlah--;
        data[jumlah] = null;
        waktuDatang[jumlah] = null;
        waktuPulang[jumlah] = null;
        System.out.println("Pop berhasil.");
    }

    public void lihatTop() {
        if (kosong()) {
            System.out.println("Stack pegawai kosong!");
            return;
        }
        System.out.println("Data paling atas: " + data[jumlah - 1].getNama() + " | NIP: " + data[jumlah - 1].getNIP()
                + " | Golongan: " + data[jumlah - 1].getGol());
    }

    public int hitungGajiPadaIndex(int index) {
        return data[index].hitungGajiTotal(waktuDatang[index], waktuPulang[index]);
    }

    public void searching(String cariNIP) {
        if (kosong()) {
            System.out.println("Stack pegawai masih kosong.");
            return;
        }
        for (int i = 0; i < jumlah; i++) {
            if (data[i].getNIP().equals(cariNIP)) {
                System.out.println("\nData pegawai ditemukan!");
                cetakHeader();
                data[i].cetakPegawai(waktuDatang[i], waktuPulang[i], i + 1);
                return;
            }
        }
        System.out.println("Pegawai dengan NIP " + cariNIP + " tidak ditemukan.");
    }

    private void cetakHeader() {
        System.out.printf("%-4s%-10s%-14s%-20s%-5s%-10s%-10s%-10s%-12s%-15s%-12s%-15s%-12s%n",
                "No", "NIP", "Nama", "Alamat", "Gol", "Datang", "Pulang",
                "Lama", "Jam Lembur", "Gaji Harian", "Lembur", "Total", "Status");
        System.out.println("-".repeat(180));
    }

    public void tampilkan() {
        if (kosong()) {
            System.out.println("Stack pegawai masih kosong.");
            return;
        }

        System.out.println("\n================ DAFTAR ANTREAN PEGAWAI ================");
        cetakHeader();

        int totalSemua = 0;
        int tertinggi = hitungGajiPadaIndex(0);
        int terendah = tertinggi;
        String namaTertinggi = data[0].getNama();
        String namaTerendah = namaTertinggi;
        Pegawai format = new Pegawai();

        for (int i = 0; i < jumlah; i++) {
            data[i].cetakPegawai(waktuDatang[i], waktuPulang[i], i + 1);
            int gaji = hitungGajiPadaIndex(i);
            totalSemua += gaji;
            if (gaji > tertinggi) {
                tertinggi = gaji;
                namaTertinggi = data[i].getNama();
            }
            if (gaji < terendah) {
                terendah = gaji;
                namaTerendah = data[i].getNama();
            }
        }

        System.out.println("-".repeat(180));
        int rataRata = (int) ((double) totalSemua / jumlah + 0.5);
        System.out.println("Jumlah pegawai  : " + jumlah);
        System.out.println("Rata-rata gaji  : Rp " + format.formatRibuan(rataRata));
        System.out.println("Gaji tertinggi  : Rp " + format.formatRibuan(tertinggi) + " - " + namaTertinggi);
        System.out.println("Gaji terendah   : Rp " + format.formatRibuan(terendah) + " - " + namaTerendah);
    }
}

class Orang {
    private String nama;

    public Orang() {
        this("");
    }

    public Orang(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }
}

abstract class Kendaraan {
    protected String nomorPolisi, NIP, status;
    protected Orang pemilik;
    protected Waktu waktuMasuk, waktuKeluar;

    public Kendaraan() {
        this("", "", "", "Umum", new Waktu(), new Waktu());
    }

    public Kendaraan(String nomor, String nama, String nip, String status, Waktu masuk, Waktu keluar) {
        nomorPolisi = nomor;
        pemilik = new Orang(nama);
        NIP = nip;
        this.status = status;
        waktuMasuk = masuk;
        waktuKeluar = keluar;
    }

    public String getNomorPolisi() {
        return nomorPolisi;
    }

    public String getStatus() {
        return status;
    }

    public int hitungLamaDetik() {
        int awal = waktuMasuk.konvertDetik();
        int akhir = waktuKeluar.konvertDetik();
        if (akhir < awal)
            akhir += 24 * 3600;
        return akhir - awal;
    }

    public void setKendaraan(String nomor, String nama, String nip, String status, Waktu masuk, Waktu keluar) {
        nomorPolisi = nomor;
        pemilik.setNama(nama);
        NIP = nip;
        this.status = status;
        waktuMasuk = masuk;
        waktuKeluar = keluar;
    }

    public void inputDataDasar(Scanner input) {
        int pengguna;
        System.out.print("Nomor polisi: ");
        nomorPolisi = input.nextLine();

        do {
            System.out.print("Jenis pengguna (1. Umum  2. Pegawai): ");
            pengguna = Menu.inputAngka(input);
            if (pengguna < 1 || pengguna > 2)
                System.out.println("Pilihan tidak valid!");
        } while (pengguna < 1 || pengguna > 2);

        if (pengguna == 2) {
            status = "Pegawai";
            System.out.print("Nama pegawai: ");
            pemilik.setNama(input.nextLine());
            System.out.print("NIP pegawai: ");
            NIP = input.nextLine();
        } else {
            status = "Umum";
            pemilik.setNama("");
            NIP = "";
        }
    }

    public abstract String getJenis();

    public abstract void cetakKarakteristik();

    public abstract int hitungBiaya(int lamaDetik, boolean pegawai);

    public abstract void inputKendaraan(Scanner input);

    public void cetakData(int no) {
        Pegawai format = new Pegawai();
        String identitas = status.equals("Pegawai")
                ? pemilik.getNama() + "/" + NIP
                : "-";
        int detik = hitungLamaDetik();
        String lama = (detik / 3600) + "j " + ((detik % 3600) / 60) + "m";

        System.out.printf("%-4d%-12s%-10s%-12s%-18s%-10s%-10s%-12s%-15s",
                no, nomorPolisi, getJenis(), status, identitas,
                format.formatWaktu(waktuMasuk), format.formatWaktu(waktuKeluar),
                lama, "Rp " + format.formatRibuan(
                        hitungBiaya(detik, status.equals("Pegawai"))));
        cetakKarakteristik();
        System.out.println();
    }
}

class Mobil extends Kendaraan {
    private int jumlahPintu;

    public Mobil() {
        super();
        jumlahPintu = 4;
    }

    public void setMobil(String nomor, String nama, String nip, String status, Waktu masuk, Waktu keluar, int pintu) {
        setKendaraan(nomor, nama, nip, status, masuk, keluar);
        jumlahPintu = pintu;
    }

    @Override
    public void inputKendaraan(Scanner input) {
        inputDataDasar(input);
        do {
            System.out.print("Jumlah pintu mobil: ");
            jumlahPintu = Menu.inputAngka(input);
            if (jumlahPintu < 2 || jumlahPintu > 6)
                System.out.println("Jumlah pintu harus 2-6!");
        } while (jumlahPintu < 2 || jumlahPintu > 6);

        System.out.println("-- Waktu masuk --");
        waktuMasuk.inputWaktu(input);
        System.out.println("-- Waktu keluar --");
        waktuKeluar.inputWaktu(input);
    }

    @Override
    public String getJenis() {
        return "Mobil";
    }

    @Override
    public void cetakKarakteristik() {
        System.out.print("Jumlah pintu: " + jumlahPintu);
    }

    @Override
    public int hitungBiaya(int lamaDetik, boolean pegawai) {
        if (pegawai)
            return ((lamaDetik + 86400 - 1) / 86400) * 6000;
        return ((lamaDetik + 3600 - 1) / 3600) * 3000;
    }
}

class Truk extends Kendaraan {
    private int jumlahRoda;

    public Truk() {
        super();
        jumlahRoda = 6;
    }

    public void setTruk(String nomor, String nama, String nip, String status, Waktu masuk, Waktu keluar, int roda) {
        setKendaraan(nomor, nama, nip, status, masuk, keluar);
        jumlahRoda = roda;
    }

    @Override
    public void inputKendaraan(Scanner input) {
        inputDataDasar(input);
        do {
            System.out.print("Jumlah roda truk: ");
            jumlahRoda = Menu.inputAngka(input);
            if (jumlahRoda < 4 || jumlahRoda > 18)
                System.out.println("Jumlah roda harus 4-18!");
        } while (jumlahRoda < 4 || jumlahRoda > 18);

        System.out.println("-- Waktu masuk --");
        waktuMasuk.inputWaktu(input);
        System.out.println("-- Waktu keluar --");
        waktuKeluar.inputWaktu(input);
    }

    @Override
    public String getJenis() {
        return "Truk";
    }

    @Override
    public void cetakKarakteristik() {
        System.out.print("Jumlah roda: " + jumlahRoda);
    }

    @Override
    public int hitungBiaya(int lamaDetik, boolean pegawai) {
        return ((lamaDetik + 3600 - 1) / 3600) * 5000;
    }
}

class Motor extends Kendaraan {
    private int jumlahTak;

    public Motor() {
        super();
        jumlahTak = 4;
    }

    public void setMotor(String nomor, String nama, String nip, String status, Waktu masuk, Waktu keluar, int tak) {
        setKendaraan(nomor, nama, nip, status, masuk, keluar);
        jumlahTak = tak;
    }

    @Override
    public void inputKendaraan(Scanner input) {
        inputDataDasar(input);
        do {
            System.out.print("Jenis mesin motor (2 atau 4 tak): ");
            jumlahTak = Menu.inputAngka(input);
            if (jumlahTak != 2 && jumlahTak != 4)
                System.out.println("Isi 2 atau 4!");
        } while (jumlahTak != 2 && jumlahTak != 4);

        System.out.println("-- Waktu masuk --");
        waktuMasuk.inputWaktu(input);
        System.out.println("-- Waktu keluar --");
        waktuKeluar.inputWaktu(input);
    }

    @Override
    public String getJenis() {
        return "Motor";
    }

    @Override
    public void cetakKarakteristik() {
        System.out.print("Jenis mesin: " + jumlahTak + "-tak");
    }

    @Override
    public int hitungBiaya(int lamaDetik, boolean pegawai) {
        if (pegawai)
            return ((lamaDetik + 86400 - 1) / 86400) * 3000;
        return ((lamaDetik + 3600 - 1) / 3600) * 2000;
    }
}

class StackParkir {
    private Kendaraan[] kendaraan = new Kendaraan[10];
    private int jumlah;

    public boolean kosong() {
        return jumlah == 0;
    }

    public void push(Kendaraan data) {
        if (jumlah >= 10) {
            System.out.println("Stack parkir penuh!");
            return;
        }
        kendaraan[jumlah++] = data;
        System.out.println("Kendaraan berhasil ditambahkan ke stack parkir.");
    }

    public void pop() {
        if (kosong()) {
            System.out.println("Stack parkir kosong! Tidak ada kendaraan yang bisa dikeluarkan.");
            return;
        }
        System.out.println("Kendaraan keluar: " + kendaraan[jumlah - 1].getNomorPolisi()
                + " - " + kendaraan[jumlah - 1].getJenis());
        jumlah--;
        kendaraan[jumlah] = null;
        System.out.println("Pop berhasil.");
    }

    public void lihatTop() {
        if (kosong()) {
            System.out.println("Stack parkir kosong!");
            return;
        }
        System.out.println("Kendaraan paling atas: " + kendaraan[jumlah - 1].getJenis()
                + " | Nomor polisi: " + kendaraan[jumlah - 1].getNomorPolisi()
                + " | Pengguna: " + kendaraan[jumlah - 1].getStatus());
    }

    private void cetakHeader() {
        System.out.printf("%-4s%-12s%-10s%-12s%-18s%-10s%-10s%-12s%-15s%s%n",
                "No", "No Polisi", "Jenis", "Pengguna", "Nama/NIP",
                "Masuk", "Keluar", "Lama", "Biaya", "Karakteristik");
        System.out.println("-".repeat(125));
    }

    public void searching(String cariNomor) {
        if (kosong()) {
            System.out.println("Stack parkir masih kosong.");
            return;
        }
        for (int i = 0; i < jumlah; i++) {
            if (kendaraan[i].getNomorPolisi().equals(cariNomor)) {
                System.out.println("\nData kendaraan ditemukan!");
                cetakHeader();
                kendaraan[i].cetakData(i + 1);
                return;
            }
        }
        System.out.println("Kendaraan dengan nomor polisi " + cariNomor + " tidak ditemukan.");
    }

    public void tampilkan() {
        if (kosong()) {
            System.out.println("Stack parkir masih kosong.");
            return;
        }
        System.out.println("\n================ LAPORAN ANTREAN PARKIR ================");
        cetakHeader();
        int total = 0;
        Pegawai format = new Pegawai();
        for (int i = 0; i < jumlah; i++) {
            kendaraan[i].cetakData(i + 1);
            total += kendaraan[i].hitungBiaya(
                    kendaraan[i].hitungLamaDetik(),
                    kendaraan[i].getStatus().equals("Pegawai"));
        }
        System.out.println("-".repeat(125));
        System.out.println("Jumlah kendaraan : " + jumlah);
        System.out.println("Total pendapatan  : Rp " + format.formatRibuan(total));
    }
}

class Menu {
    private int pilihan;
    private StackPegawai stackPegawai = new StackPegawai();
    private StackParkir stackParkir = new StackParkir();

    public static int inputAngka(Scanner input) {
        while (true) {
            String teks = input.nextLine();
            try {
                return Integer.parseInt(teks.trim());
            } catch (NumberFormatException e) {
                System.out.print("Masukkan angka yang valid: ");
            }
        }
    }

    private void inputPegawai(Scanner input) {
        Pegawai data = new Pegawai();
        Waktu datang = new Waktu();
        Waktu pulang = new Waktu();
        data.inputPegawai(input);
        System.out.println("\n=== WAKTU DATANG ===");
        datang.inputWaktu(input);
        System.out.println("\n=== WAKTU PULANG ===");
        pulang.inputWaktu(input);
        stackPegawai.push(data, datang, pulang);
    }

    private void inputKendaraan(Scanner input) {
        int jenis;
        do {
            System.out.print("Jenis kendaraan (1. Mobil  2. Truk  3. Motor): ");
            jenis = inputAngka(input);
            if (jenis < 1 || jenis > 3)
                System.out.println("Pilihan tidak valid!");
        } while (jenis < 1 || jenis > 3);

        Kendaraan baru;
        if (jenis == 1)
            baru = new Mobil();
        else if (jenis == 2)
            baru = new Truk();
        else
            baru = new Motor();

        baru.inputKendaraan(input);
        stackParkir.push(baru);
    }

    public void menuUtama(Scanner input) {
        do {
            System.out.println("\n========== MENU UTAMA ==========");
            System.out.println("1. Program Pegawai");
            System.out.println("2. Program Parkir");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = inputAngka(input);

            switch (pilihan) {
                case 1:
                    menuPegawai(input);
                    break;
                case 2:
                    menuParkir(input);
                    break;
                case 3:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia!");
                    break;
            }
        } while (pilihan != 3);
    }

    public void menuPegawai(Scanner input) {
        int pilih;
        do {
            System.out.println("\n========== STACK PEGAWAI ==========");
            System.out.println("1. Push (Tambah Pegawai)");
            System.out.println("2. Pop (Hapus Pegawai Teratas)");
            System.out.println("3. Tampilkan Stack dan Laporan Gaji");
            System.out.println("4. Lihat Top");
            System.out.println("5. Searching Pegawai (berdasarkan NIP)");
            System.out.println("6. Kembali ke Menu Utama");
            System.out.print("Pilih menu: ");
            pilih = inputAngka(input);

            switch (pilih) {
                case 1:
                    inputPegawai(input);
                    break;
                case 2:
                    stackPegawai.pop();
                    break;
                case 3:
                    stackPegawai.tampilkan();
                    break;
                case 4:
                    stackPegawai.lihatTop();
                    break;
                case 5:
                    System.out.print("Masukkan NIP pegawai yang dicari: ");
                    stackPegawai.searching(input.nextLine());
                    break;
                case 6:
                    System.out.println("Kembali ke Menu Utama...");
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia!");
                    break;
            }
        } while (pilih != 6);
    }

    public void menuParkir(Scanner input) {
        int pilih;
        do {
            System.out.println("\n========== STACK PARKIR ==========");
            System.out.println("1. Push (Kendaraan Masuk)");
            System.out.println("2. Pop (Kendaraan Teratas Keluar)");
            System.out.println("3. Tampilkan Stack dan Laporan Parkir");
            System.out.println("4. Lihat Top");
            System.out.println("5. Searching Kendaraan (berdasarkan nomor polisi)");
            System.out.println("6. Kembali ke Menu Utama");
            System.out.print("Pilih menu: ");
            pilih = inputAngka(input);

            switch (pilih) {
                case 1:
                    inputKendaraan(input);
                    break;
                case 2:
                    stackParkir.pop();
                    break;
                case 3:
                    stackParkir.tampilkan();
                    break;
                case 4:
                    stackParkir.lihatTop();
                    break;
                case 5:
                    System.out.print("Masukkan nomor polisi yang dicari: ");
                    stackParkir.searching(input.nextLine());
                    break;
                case 6:
                    System.out.println("Kembali ke Menu Utama...");
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia!");
                    break;
            }
        } while (pilih != 6);
    }
}

public class GajiParkirStack_250012_250051_250093 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Menu menu = new Menu();
        menu.menuUtama(input);
        input.close();
    }
}