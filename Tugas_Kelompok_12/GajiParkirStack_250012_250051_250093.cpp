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

#include <iostream>
#include <iomanip>
#include <string>

using namespace std;

class Waktu
{
private:
    int jam;
    int menit;
    int detik;

public:
    Waktu(int jam = 0, int menit = 0, int detik = 0)
    {
        this->jam = 0;
        this->menit = 0;
        this->detik = 0;
        setWaktu(jam, menit, detik);
    }

    int getJam()
    {
        return jam;
    }
    int getMenit()
    {
        return menit;
    }
    int getDetik()
    {
        return detik;
    }

    void setJam(int jam)
    {
        if (jam >= 0 && jam < 24)
        {
            this->jam = jam;
        }
        else
        {
            this->jam = 0;
            cout << "Jam harus 0-23." << endl;
        }
    }

    void setMenit(int menit)
    {
        if (menit >= 0 && menit < 60)
        {
            this->menit = menit;
        }
        else
        {
            this->menit = 0;
            cout << "Menit harus 0-59." << endl;
        }
    }

    void setDetik(int detik)
    {
        if (detik >= 0 && detik < 60)
        {
            this->detik = detik;
        }
        else
        {
            this->detik = 0;
            cout << "Detik harus 0-59." << endl;
        }
    }

    void setWaktu(int jam, int menit, int detik)
    {
        setJam(jam);
        setMenit(menit);
        setDetik(detik);
    }

    void inputWaktu()
    {
        int jam, menit, detik;

        do
        {
            cout << "Masukkan Jam (0-23): ";
            cin >> jam;
            if (jam < 0 || jam >= 24)
            {
                cout << "Jam harus 0-23." << endl;
            }
        } while (jam < 0 || jam >= 24);

        do
        {
            cout << "Masukkan Menit (0-59): ";
            cin >> menit;
            if (menit < 0 || menit >= 60)
            {
                cout << "Menit harus 0-59." << endl;
            }
        } while (menit < 0 || menit >= 60);

        do
        {
            cout << "Masukkan Detik (0-59): ";
            cin >> detik;
            if (detik < 0 || detik >= 60)
            {
                cout << "Detik harus 0-59." << endl;
            }
        } while (detik < 0 || detik >= 60);

        setWaktu(jam, menit, detik);
        cin.ignore();
    }

    int konvertDetik()
    {
        return jam * 3600 + menit * 60 + detik;
    }
};

class Person
{
protected:
    string nama;
    string alamat;

public:
    Person(string nama = "", string alamat = "")
    {
        this->nama = nama;
        this->alamat = alamat;
    }

    string getNama()
    {
        return nama;
    }
    string getAlamat()
    {
        return alamat;
    }

    void setNama(string nama)
    {
        this->nama = nama;
    }
    void setAlamat(string alamat)
    {
        this->alamat = alamat;
    }

    void setPerson(string nama, string alamat)
    {
        this->nama = nama;
        this->alamat = alamat;
    }

    void inputPerson()
    {
        cout << "Masukkan nama: ";
        getline(cin, nama);
        cout << "Masukkan alamat: ";
        getline(cin, alamat);
    }

    void cetakPerson()
    {
        cout << "Nama   : " << nama << endl;
        cout << "Alamat : " << alamat << endl;
    }
};

class Pegawai : public Person
{
private:
    string NIP;
    int gol;

public:
    Pegawai(string nama = "", string NIP = "", int gol = 0, string alamat = "")
        : Person(nama, alamat)
    {
        this->NIP = NIP;
        this->gol = gol;
    }

    string getNIP()
    {
        return NIP;
    }
    int getGol()
    {
        return gol;
    }

    void setNIP(string NIP)
    {
        this->NIP = NIP;
    }
    void setGol(int gol)
    {
        this->gol = gol;
    }

    void setPegawai(string nama, string NIP, int gol, string alamat = "")
    {
        setPerson(nama, alamat);
        this->NIP = NIP;
        this->gol = gol;
    }

    void inputPegawai()
    {
        cout << "Masukkan NIP pegawai: ";
        getline(cin, NIP);
        cout << "Masukkan nama pegawai: ";
        setNamaFromInput();
        cout << "Masukkan alamat pegawai: ";
        string alamat;
        getline(cin, alamat);
        setAlamat(alamat);

        do
        {
            cout << "Masukkan golongan: ";
            cin >> gol;
            if (gol < 1 || gol > 4)
            {
                cout << "Golongan tidak valid." << endl;
                cout << "Silahkan pilih golongan dengan rentang 1-4!" << endl
                     << endl;
            }
        } while (gol < 1 || gol > 4);
        cin.ignore();
    }

    void setNamaFromInput()
    {
        string nama;
        getline(cin, nama);
        setNama(nama);
    }

    int hitungGajiHarian()
    {
        if (gol == 1)
        {
            return 150000;
        }
        else if (gol == 2)
        {
            return 200000;
        }
        else if (gol == 3)
        {
            return 400000;
        }
        else if (gol == 4)
        {
            return 500000;
        }
        return 0;
    }

    int hitungLembur()
    {
        if (gol == 1)
        {
            return 50000;
        }
        else if (gol == 2)
        {
            return 75000;
        }
        else if (gol == 3)
        {
            return 150000;
        }
        else if (gol == 4)
        {
            return 200000;
        }
        return 0;
    }

    Waktu hitungLamaKerja(Waktu datang, Waktu pulang)
    {
        int totalDatang = datang.konvertDetik();
        int totalPulang = pulang.konvertDetik();
        if (totalPulang < totalDatang)
        {
            totalPulang += 24 * 3600;
        }

        int selisih = totalPulang - totalDatang;
        return Waktu(selisih / 3600, (selisih % 3600) / 60, selisih % 60);
    }

    int hitungJamLembur(Waktu datang, Waktu pulang)
    {
        Waktu lama = hitungLamaKerja(datang, pulang);
        int totalDetik = lama.konvertDetik();
        if (totalDetik < 9 * 3600)
        {
            return 0;
        }
        int detikLembur = totalDetik - 8 * 3600;
        return detikLembur / 3600;
    }

    int hitungGajiLembur(Waktu datang, Waktu pulang)
    {
        return hitungJamLembur(datang, pulang) * hitungLembur();
    }

    int hitungGajiTotal(Waktu datang, Waktu pulang)
    {
        return hitungGajiHarian() + hitungGajiLembur(datang, pulang);
    }

    string hitungStatus(Waktu datang, Waktu pulang)
    {
        Waktu lama = hitungLamaKerja(datang, pulang);
        if (lama.konvertDetik() < 8 * 3600)
        {
            return "peringatan";
        }
        return "ok";
    }

    string formatRibuan(int angka)
    {
        string strAngka = to_string(angka);
        string hasil = "";
        int hitung = 0;
        for (int i = static_cast<int>(strAngka.length()) - 1; i >= 0; i--)
        {
            hasil = strAngka[i] + hasil;
            hitung++;
            if (hitung % 3 == 0 && i > 0)
            {
                hasil = "." + hasil;
            }
        }
        return hasil;
    }

    string formatWaktu(Waktu waktu)
    {
        string hasil = "";
        if (waktu.getJam() < 10)
        {
            hasil += "0";
        }
        hasil += to_string(waktu.getJam()) + ":";
        if (waktu.getMenit() < 10)
        {
            hasil += "0";
        }
        hasil += to_string(waktu.getMenit()) + ":";
        if (waktu.getDetik() < 10)
        {
            hasil += "0";
        }
        hasil += to_string(waktu.getDetik());
        return hasil;
    }

    void cetakPegawai(Waktu datang, Waktu pulang, int no)
    {
        Waktu lamaKerja = hitungLamaKerja(datang, pulang);
        cout << left
             << setw(4) << no
             << setw(10) << getNIP()
             << setw(14) << getNama()
             << setw(20) << getAlamat()
             << setw(5) << getGol()
             << setw(10) << formatWaktu(datang)
             << setw(10) << formatWaktu(pulang)
             << setw(10) << formatWaktu(lamaKerja)
             << setw(12) << hitungJamLembur(datang, pulang)
             << setw(15) << formatRibuan(hitungGajiHarian())
             << setw(12) << formatRibuan(hitungGajiLembur(datang, pulang))
             << setw(15) << formatRibuan(hitungGajiTotal(datang, pulang))
             << setw(12) << hitungStatus(datang, pulang) << endl;
    }
};

class StackPegawai
{
private:
    Pegawai data[10];
    Waktu waktuDatang[10];
    Waktu waktuPulang[10];
    int jumlah;

public:
    StackPegawai()
    {
        jumlah = 0;
    }

    int getJumlah()
    {
        return jumlah;
    }
    bool kosong()
    {
        return jumlah == 0;
    }

    Pegawai getPegawai(int index)
    {
        return data[index];
    }
    Waktu getWaktuDatang(int index)
    {
        return waktuDatang[index];
    }
    Waktu getWaktuPulang(int index)
    {
        return waktuPulang[index];
    }

    void push(Pegawai pegawai, Waktu datang, Waktu pulang)
    {
        if (jumlah >= 10)
        {
            cout << "Stack pegawai penuh!" << endl;
            return;
        }
        data[jumlah] = pegawai;
        waktuDatang[jumlah] = datang;
        waktuPulang[jumlah] = pulang;
        jumlah++;
        cout << "Data pegawai berhasil ditambahkan ke stack." << endl;
    }

    void pop()
    {
        if (kosong())
        {
            cout << "Stack pegawai kosong! Tidak ada data yang bisa dihapus." << endl;
            return;
        }
        cout << "Pegawai yang dikeluarkan dari stack: "
             << data[jumlah - 1].getNama() << " (NIP: " << data[jumlah - 1].getNIP() << ")" << endl;
        jumlah--;
        cout << "Pop berhasil." << endl;
    }

    void lihatTop()
    {
        if (kosong())
        {
            cout << "Stack pegawai kosong!" << endl;
            return;
        }
        cout << "Data paling atas: " << data[jumlah - 1].getNama()
             << " | NIP: " << data[jumlah - 1].getNIP()
             << " | Golongan: " << data[jumlah - 1].getGol() << endl;
    }

    int hitungGajiPadaIndex(int index)
    {
        return data[index].hitungGajiTotal(waktuDatang[index], waktuPulang[index]);
    }

    void searching(string cariNIP)
    {
        if (kosong())
        {
            cout << "Stack pegawai masih kosong." << endl;
            return;
        }

        for (int i = 0; i < jumlah; i++)
        {
            if (data[i].getNIP() == cariNIP)
            {
                cout << endl
                     << "Data pegawai ditemukan!" << endl;
                cout << left << setw(4) << "No" << setw(10) << "NIP"
                     << setw(14) << "Nama" << setw(20) << "Alamat"
                     << setw(5) << "Gol" << setw(10) << "Datang"
                     << setw(10) << "Pulang" << setw(10) << "Lama"
                     << setw(12) << "Jam Lembur" << setw(15) << "Gaji Harian"
                     << setw(12) << "Lembur" << setw(15) << "Total"
                     << setw(12) << "Status" << endl;
                cout << string(180, '-') << endl;
                data[i].cetakPegawai(waktuDatang[i], waktuPulang[i], i + 1);
                return;
            }
        }
        cout << "Pegawai dengan NIP " << cariNIP << " tidak ditemukan." << endl;
    }

    void tampilkan()
    {
        if (kosong())
        {
            cout << "Stack pegawai masih kosong." << endl;
            return;
        }

        cout << endl
             << "================ DAFTAR STACK PEGAWAI ================" << endl;
        cout << left << setw(4) << "No" << setw(10) << "NIP"
             << setw(14) << "Nama" << setw(20) << "Alamat"
             << setw(5) << "Gol" << setw(10) << "Datang"
             << setw(10) << "Pulang" << setw(10) << "Lama"
             << setw(12) << "Jam Lembur" << setw(15) << "Gaji Harian"
             << setw(12) << "Lembur" << setw(15) << "Total"
             << setw(12) << "Status" << endl;
        cout << string(180, '-') << endl;

        int totalSemua = 0;
        int tertinggi = hitungGajiPadaIndex(0);
        int terendah = tertinggi;
        string namaTertinggi = data[0].getNama();
        string namaTerendah = namaTertinggi;
        Pegawai format;

        for (int i = 0; i < jumlah; i++)
        {
            data[i].cetakPegawai(waktuDatang[i], waktuPulang[i], i + 1);
            int gaji = hitungGajiPadaIndex(i);
            totalSemua += gaji;
            if (gaji > tertinggi)
            {
                tertinggi = gaji;
                namaTertinggi = data[i].getNama();
            }
            if (gaji < terendah)
            {
                terendah = gaji;
                namaTerendah = data[i].getNama();
            }
        }

        cout << string(180, '-') << endl;
        int rataRata = static_cast<int>(static_cast<double>(totalSemua) / jumlah + 0.5);
        cout << "Jumlah pegawai  : " << jumlah << endl;
        cout << "Rata-rata gaji  : Rp " << format.formatRibuan(rataRata) << endl;
        cout << "Gaji tertinggi  : Rp " << format.formatRibuan(tertinggi)
             << " - " << namaTertinggi << endl;
        cout << "Gaji terendah   : Rp " << format.formatRibuan(terendah)
             << " - " << namaTerendah << endl;
    }
};

class Orang
{
private:
    string nama;

public:
    Orang(string nama = "")
    {
        this->nama = nama;
    }

    string getNama()
    {
        return nama;
    }
    void setNama(string nama)
    {
        this->nama = nama;
    }
};

class Kendaraan
{
protected:
    string nomorPolisi, NIP, status;
    Orang pemilik;
    Waktu waktuMasuk, waktuKeluar;

public:
    Kendaraan(string nomor = "", string nama = "", string nip = "",
              string status = "Umum", Waktu masuk = Waktu(),
              Waktu keluar = Waktu())
    {
        nomorPolisi = nomor;
        pemilik.setNama(nama);
        NIP = nip;
        this->status = status;
        waktuMasuk = masuk;
        waktuKeluar = keluar;
    }

    virtual ~Kendaraan() {}

    string getNomorPolisi()
    {
        return nomorPolisi;
    }
    string getStatus()
    {
        return status;
    }

    int hitungLamaDetik()
    {
        int awal = waktuMasuk.konvertDetik();
        int akhir = waktuKeluar.konvertDetik();

        if (akhir < awal)
        {
            akhir += 24 * 3600;
        }

        return akhir - awal;
    }

    void setKendaraan(string nomor, string nama, string nip, string status, Waktu masuk, Waktu keluar)
    {
        nomorPolisi = nomor;
        pemilik.setNama(nama);
        NIP = nip;
        this->status = status;
        waktuMasuk = masuk;
        waktuKeluar = keluar;
    }

    void inputDataDasar()
    {
        int pengguna;

        cout << "Nomor polisi: ";
        getline(cin, nomorPolisi);

        do
        {
            cout << "Jenis pengguna (1. Umum  2. Pegawai): ";
            cin >> pengguna;

            if (pengguna < 1 || pengguna > 2)
            {
                cout << "Pilihan tidak valid!" << endl;
            }
        } while (pengguna < 1 || pengguna > 2);

        cin.ignore();

        if (pengguna == 2)
        {
            status = "Pegawai";

            cout << "Nama pegawai: ";
            string nama;
            getline(cin, nama);
            pemilik.setNama(nama);

            cout << "NIP pegawai: ";
            getline(cin, NIP);
        }
        else
        {
            status = "Umum";
            pemilik.setNama("");
            NIP = "";
        }
    }

    virtual string getJenis() = 0;
    virtual void cetakKarakteristik() = 0;
    virtual int hitungBiaya(int lamaDetik, bool pegawai) = 0;
    virtual void inputKendaraan() = 0;

    void cetakData(int no)
    {
        Pegawai format;

        string identitas = (status == "Pegawai")
                               ? pemilik.getNama() + "/" + NIP
                               : "-";

        int detik = hitungLamaDetik();

        string lama = to_string(detik / 3600) + "j " +
                      to_string((detik % 3600) / 60) + "m";

        cout << left
             << setw(4) << no
             << setw(12) << nomorPolisi
             << setw(10) << getJenis()
             << setw(12) << status
             << setw(18) << identitas
             << setw(10) << format.formatWaktu(waktuMasuk)
             << setw(10) << format.formatWaktu(waktuKeluar)
             << setw(12) << lama
             << setw(15) << ("Rp " + format.formatRibuan(hitungBiaya(detik, status == "Pegawai")));

        cetakKarakteristik();

        cout << endl;
    }
};

class Mobil : public Kendaraan
{
private:
    int jumlahPintu;

public:
    Mobil(string nomor = "", string nama = "", string nip = "",
          string status = "Umum", Waktu masuk = Waktu(),
          Waktu keluar = Waktu(), int pintu = 4)
        : Kendaraan(nomor, nama, nip, status, masuk, keluar)
    {
        jumlahPintu = pintu;
    }

    void setMobil(string nomor, string nama, string nip, string status, Waktu masuk, Waktu keluar, int pintu)
    {
        setKendaraan(nomor, nama, nip, status, masuk, keluar);
        jumlahPintu = pintu;
    }

    void inputKendaraan() override
    {
        inputDataDasar();

        do
        {
            cout << "Jumlah pintu mobil: ";
            cin >> jumlahPintu;

            if (jumlahPintu < 2 || jumlahPintu > 6)
            {
                cout << "Jumlah pintu harus 2-6!" << endl;
            }
        } while (jumlahPintu < 2 || jumlahPintu > 6);

        cin.ignore();

        cout << "-- Waktu masuk --" << endl;
        waktuMasuk.inputWaktu();

        cout << "-- Waktu keluar --" << endl;
        waktuKeluar.inputWaktu();
    }

    string getJenis() override
    {
        return "Mobil";
    }

    void cetakKarakteristik() override
    {
        cout << "Jumlah pintu: " << jumlahPintu;
    }

    int hitungBiaya(int lamaDetik, bool pegawai) override
    {
        if (pegawai)
        {
            return ((lamaDetik + 86400 - 1) / 86400) * 6000;
        }

        return ((lamaDetik + 3600 - 1) / 3600) * 3000;
    }
};

class Truk : public Kendaraan
{
private:
    int jumlahRoda;

public:
    Truk(string nomor = "", string nama = "", string nip = "",
         string status = "Umum", Waktu masuk = Waktu(),
         Waktu keluar = Waktu(), int roda = 6)
        : Kendaraan(nomor, nama, nip, status, masuk, keluar)
    {
        jumlahRoda = roda;
    }

    void setTruk(string nomor, string nama, string nip, string status, Waktu masuk, Waktu keluar, int roda)
    {
        setKendaraan(nomor, nama, nip, status, masuk, keluar);
        jumlahRoda = roda;
    }

    void inputKendaraan() override
    {
        inputDataDasar();

        do
        {
            cout << "Jumlah roda truk: ";
            cin >> jumlahRoda;

            if (jumlahRoda < 4 || jumlahRoda > 18)
            {
                cout << "Jumlah roda harus 4-18!" << endl;
            }
        } while (jumlahRoda < 4 || jumlahRoda > 18);

        cin.ignore();

        cout << "-- Waktu masuk --" << endl;
        waktuMasuk.inputWaktu();

        cout << "-- Waktu keluar --" << endl;
        waktuKeluar.inputWaktu();
    }

    string getJenis() override
    {
        return "Truk";
    }

    void cetakKarakteristik() override
    {
        cout << "Jumlah roda: " << jumlahRoda;
    }

    int hitungBiaya(int lamaDetik, bool pegawai) override
    {
        (void)pegawai;
        return ((lamaDetik + 3600 - 1) / 3600) * 5000;
    }
};

class Motor : public Kendaraan
{
private:
    int jumlahTak;

public:
    Motor(string nomor = "", string nama = "", string nip = "",
          string status = "Umum", Waktu masuk = Waktu(),
          Waktu keluar = Waktu(), int tak = 4)
        : Kendaraan(nomor, nama, nip, status, masuk, keluar)
    {
        jumlahTak = tak;
    }

    void setMotor(string nomor, string nama, string nip, string status, Waktu masuk, Waktu keluar, int tak)
    {
        setKendaraan(nomor, nama, nip, status, masuk, keluar);
        jumlahTak = tak;
    }

    void inputKendaraan() override
    {
        inputDataDasar();

        do
        {
            cout << "Jenis mesin motor (2 atau 4 tak): ";
            cin >> jumlahTak;

            if (jumlahTak != 2 && jumlahTak != 4)
            {
                cout << "Isi 2 atau 4!" << endl;
            }
        } while (jumlahTak != 2 && jumlahTak != 4);

        cin.ignore();

        cout << "-- Waktu masuk --" << endl;
        waktuMasuk.inputWaktu();

        cout << "-- Waktu keluar --" << endl;
        waktuKeluar.inputWaktu();
    }

    string getJenis() override
    {
        return "Motor";
    }

    void cetakKarakteristik() override
    {
        cout << "Jenis mesin: " << jumlahTak << "-tak";
    }

    int hitungBiaya(int lamaDetik, bool pegawai) override
    {
        if (pegawai)
        {
            return ((lamaDetik + 86400 - 1) / 86400) * 3000;
        }

        return ((lamaDetik + 3600 - 1) / 3600) * 2000;
    }
};

class StackParkir
{
private:
    Kendaraan *kendaraan[10];
    int jumlah;

public:
    StackParkir()
    {
        jumlah = 0;
    }

    ~StackParkir()
    {
        for (int i = 0; i < jumlah; i++)
        {
            delete kendaraan[i];
        }
    }

    bool kosong()
    {
        return jumlah == 0;
    }

    void push(Kendaraan *data)
    {
        if (jumlah >= 10)
        {
            delete data;
            cout << "Stack parkir penuh!" << endl;
            return;
        }
        kendaraan[jumlah++] = data;
        cout << "Kendaraan berhasil ditambahkan ke stack parkir." << endl;
    }

    void pop()
    {
        if (kosong())
        {
            cout << "Stack parkir kosong! Tidak ada kendaraan yang bisa dikeluarkan." << endl;
            return;
        }
        cout << "Kendaraan keluar: " << kendaraan[jumlah - 1]->getNomorPolisi()
             << " - " << kendaraan[jumlah - 1]->getJenis() << endl;
        delete kendaraan[jumlah - 1];
        jumlah--;
        kendaraan[jumlah] = nullptr;
        cout << "Pop berhasil." << endl;
    }

    void lihatTop()
    {
        if (kosong())
        {
            cout << "Stack parkir kosong!" << endl;
            return;
        }
        cout << "Kendaraan paling atas: " << kendaraan[jumlah - 1]->getJenis()
             << " | Nomor polisi: " << kendaraan[jumlah - 1]->getNomorPolisi()
             << " | Pengguna: " << kendaraan[jumlah - 1]->getStatus() << endl;
    }

    void searching(string cariNomor)
    {
        if (kosong())
        {
            cout << "Stack parkir masih kosong." << endl;
            return;
        }

        for (int i = 0; i < jumlah; i++)
        {
            if (kendaraan[i]->getNomorPolisi() == cariNomor)
            {
                cout << endl
                     << "Data kendaraan ditemukan!" << endl;
                cout << left << setw(4) << "No" << setw(12) << "No Polisi"
                     << setw(10) << "Jenis" << setw(12) << "Pengguna"
                     << setw(18) << "Nama/NIP" << setw(10) << "Masuk"
                     << setw(10) << "Keluar" << setw(12) << "Lama"
                     << setw(15) << "Biaya" << "Karakteristik" << endl;
                cout << string(125, '-') << endl;
                kendaraan[i]->cetakData(i + 1);
                return;
            }
        }
        cout << "Kendaraan dengan nomor polisi " << cariNomor << " tidak ditemukan." << endl;
    }

    void tampilkan()
    {
        if (kosong())
        {
            cout << "Stack parkir masih kosong." << endl;
            return;
        }
        cout << endl
             << "================ LAPORAN STACK PARKIR ================" << endl;
        cout << left << setw(4) << "No" << setw(12) << "No Polisi"
             << setw(10) << "Jenis" << setw(12) << "Pengguna"
             << setw(18) << "Nama/NIP" << setw(10) << "Masuk"
             << setw(10) << "Keluar" << setw(12) << "Lama"
             << setw(15) << "Biaya" << "Karakteristik" << endl;
        cout << string(125, '-') << endl;
        int total = 0;
        Pegawai format;
        for (int i = 0; i < jumlah; i++)
        {
            kendaraan[i]->cetakData(i + 1);
            total += kendaraan[i]->hitungBiaya(
                kendaraan[i]->hitungLamaDetik(),
                kendaraan[i]->getStatus() == "Pegawai");
        }
        cout << string(125, '-') << endl;
        cout << "Jumlah kendaraan : " << jumlah << endl;
        cout << "Total pendapatan  : Rp " << format.formatRibuan(total) << endl;
    }
};

class Menu
{
private:
    int pilihan;
    StackPegawai stackPegawai;
    StackParkir stackParkir;

    void inputPegawai()
    {
        Pegawai data;
        Waktu datang, pulang;
        data.inputPegawai();
        cout << endl
             << "=== WAKTU DATANG ===" << endl;
        datang.inputWaktu();
        cout << endl
             << "=== WAKTU PULANG ===" << endl;
        pulang.inputWaktu();
        stackPegawai.push(data, datang, pulang);
    }

    void inputKendaraan()
    {
        int jenis;
        do
        {
            cout << "Jenis kendaraan (1. Mobil  2. Truk  3. Motor): ";
            cin >> jenis;
            if (jenis < 1 || jenis > 3)
            {
                cout << "Pilihan tidak valid!" << endl;
            }
        } while (jenis < 1 || jenis > 3);
        cin.ignore();

        Kendaraan *baru;
        if (jenis == 1)
        {
            baru = new Mobil();
        }
        else if (jenis == 2)
        {
            baru = new Truk();
        }
        else
        {
            baru = new Motor();
        }
        baru->inputKendaraan();
        stackParkir.push(baru);
    }

public:
    Menu()
    {
        pilihan = 0;
    }

    void menuUtama()
    {
        do
        {
            cout << endl
                 << "========== MENU UTAMA ==========" << endl;
            cout << "1. Program Pegawai" << endl;
            cout << "2. Program Parkir" << endl;
            cout << "3. Keluar" << endl;
            cout << "Pilih menu: ";
            cin >> pilihan;
            cin.ignore();
            switch (pilihan)
            {
            case 1:
                menuPegawai();
                break;
            case 2:
                menuParkir();
                break;
            case 3:
                cout << "Program selesai." << endl;
                break;
            default:
                cout << "Pilihan tidak tersedia!" << endl;
                break;
            }
        } while (pilihan != 3);
    }

    void menuPegawai()
    {
        int pilih;
        do
        {
            cout << endl
                 << "========== STACK PEGAWAI ==========" << endl;
            cout << "1. Push (Tambah Pegawai)" << endl;
            cout << "2. Pop (Hapus Pegawai Teratas)" << endl;
            cout << "3. Tampilkan Stack dan Laporan Gaji" << endl;
            cout << "4. Lihat Top" << endl;
            cout << "5. Searching Pegawai (berdasarkan NIP)" << endl;
            cout << "6. Kembali ke Menu Utama" << endl;
            cout << "Pilih menu: ";
            cin >> pilih;
            cin.ignore();
            switch (pilih)
            {
            case 1:
                inputPegawai();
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
            {
                string nip;
                cout << "Masukkan NIP pegawai yang dicari: ";
                getline(cin, nip);
                stackPegawai.searching(nip);
                break;
            }
            case 6:
                cout << "Kembali ke Menu Utama..." << endl;
                break;
            default:
                cout << "Pilihan tidak tersedia!" << endl;
                break;
            }
        } while (pilih != 6);
    }

    void menuParkir()
    {
        int pilih;
        do
        {
            cout << endl
                 << "========== STACK PARKIR ==========" << endl;
            cout << "1. Push (Kendaraan Masuk)" << endl;
            cout << "2. Pop (Kendaraan Teratas Keluar)" << endl;
            cout << "3. Tampilkan Stack dan Laporan Parkir" << endl;
            cout << "4. Lihat Top" << endl;
            cout << "5. Searching Kendaraan (berdasarkan nomor polisi)" << endl;
            cout << "6. Kembali ke Menu Utama" << endl;
            cout << "Pilih menu: ";
            cin >> pilih;
            cin.ignore();
            switch (pilih)
            {
            case 1:
                inputKendaraan();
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
            {
                string nomor;
                cout << "Masukkan nomor polisi yang dicari: ";
                getline(cin, nomor);
                stackParkir.searching(nomor);
                break;
            }
            case 6:
                cout << "Kembali ke Menu Utama..." << endl;
                break;
            default:
                cout << "Pilihan tidak tersedia!" << endl;
                break;
            }
        } while (pilih != 6);
    }
};

int main()
{
    Menu menu;
    menu.menuUtama();
    return 0;
}