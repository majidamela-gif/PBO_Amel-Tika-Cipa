"""
Nama Program : Program Gaji dan Parkir menggunakan Queue
Anggota      : - Amela Dzakiah Majid (140810250051)
               - Atika Shafira (140810250093)
               - Syifa Dwi Amirah (140810250012)
Tanggal Buat : 24 November 2026
Deskripsi    : Program OOP untuk menghitung gaji harian dan lembur pegawai
               serta biaya parkir kendaraan menggunakan inheritance dan
               polymorphism. Data dikelola dalam Array of Object berbasis
               Queue dengan operasi enqueue, dequeue, tampilkan, lihat front,
               dan searching.
"""
class Waktu:
  def __init__(self, jam=0, menit=0, detik=0):
    self._jam = 0
    self._menit = 0
    self._detik = 0
    self.set_waktu(jam, menit, detik)

  def get_jam(self):
    return self._jam

  def get_menit(self):
    return self._menit

  def get_detik(self):
    return self._detik

  def set_jam(self, jam):
    if 0 <= jam < 24:
      self._jam = jam
    else:
      self._jam = 0
      print("Jam harus 0-23.")

  def set_menit(self, menit):
    if 0 <= menit < 60:
      self._menit = menit
    else:
      self._menit = 0
      print("Menit harus 0-59.")

  def set_detik(self, detik):
    if 0 <= detik < 60:
      self._detik = detik
    else:
      self._detik = 0
      print("Detik harus 0-59.")

  def set_waktu(self, jam, menit, detik):
    self.set_jam(jam)
    self.set_menit(menit)
    self.set_detik(detik)

  def input_waktu(self):
    while True:
      try:
        jam = int(input("Masukkan Jam (0-23): "))
        if 0 <= jam < 24:
          break
        print("Jam harus 0-23.")
      except ValueError:
        print("Masukkan angka yang valid.")

    while True:
      try:
        menit = int(input("Masukkan Menit (0-59): "))
        if 0 <= menit < 60:
          break
        print("Menit harus 0-59.")
      except ValueError:
        print("Masukkan angka yang valid.")

    while True:
      try:
        detik = int(input("Masukkan Detik (0-59): "))
        if 0 <= detik < 60:
          break
        print("Detik harus 0-59.")
      except ValueError:
        print("Masukkan angka yang valid.")

    self.set_waktu(jam, menit, detik)

  def konvert_detik(self):
    return self._jam * 3600 + self._menit * 60 + self._detik


class Person:
  def __init__(self, nama="", alamat=""):
    self._nama = nama
    self._alamat = alamat

  def get_nama(self):
    return self._nama

  def get_alamat(self):
    return self._alamat

  def set_nama(self, nama):
    self._nama = nama

  def set_alamat(self, alamat):
    self._alamat = alamat

  def set_person(self, nama, alamat):
    self._nama = nama
    self._alamat = alamat

  def input_person(self):
    self._nama = input("Masukkan nama: ")
    self._alamat = input("Masukkan alamat: ")

  def cetak_person(self):
    print(f"Nama   : {self._nama}")
    print(f"Alamat : {self._alamat}")


class Pegawai(Person):
  def __init__(self, nama="", nip="", gol=0, alamat=""):
    super().__init__(nama, alamat)
    self._nip = nip
    self._gol = gol

  def get_nip(self):
    return self._nip

  def get_gol(self):
    return self._gol

  def set_nip(self, nip):
    self._nip = nip

  def set_gol(self, gol):
    self._gol = gol

  def set_pegawai(self, nama, nip, gol, alamat=""):
    self.set_person(nama, alamat)
    self._nip = nip
    self._gol = gol

  def input_pegawai(self):
    self._nip = input("Masukkan NIP pegawai: ")
    self._nama = input("Masukkan nama pegawai: ")
    self._alamat = input("Masukkan alamat pegawai: ")

    while True:
      try:
        self._gol = int(input("Masukkan golongan: "))
        if 1 <= self._gol <= 4:
          break
        print("Golongan tidak valid.")
        print("Silahkan pilih golongan dengan rentang 1-4!\n")
      except ValueError:
        print("Masukkan angka yang valid.")

  def hitung_gaji_harian(self):
    if self._gol == 1:
      return 150000
    elif self._gol == 2:
      return 200000
    elif self._gol == 3:
      return 400000
    elif self._gol == 4:
      return 500000
    return 0

  def hitung_lembur(self):
    if self._gol == 1:
      return 50000
    elif self._gol == 2:
      return 75000
    elif self._gol == 3:
      return 150000
    elif self._gol == 4:
      return 200000
    return 0

  def hitung_lama_kerja(self, datang, pulang):
    total_datang = datang.konvert_detik()
    total_pulang = pulang.konvert_detik()
    if total_pulang < total_datang:
      total_pulang += 24 * 3600
    selisih = total_pulang - total_datang
    return Waktu(selisih // 3600, (selisih % 3600) // 60, selisih % 60)

  def hitung_jam_lembur(self, datang, pulang):
    lama = self.hitung_lama_kerja(datang, pulang)
    total_detik = lama.konvert_detik()
    if total_detik < 9 * 3600:
      return 0
    detik_lembur = total_detik - 8 * 3600
    return detik_lembur // 3600

  def hitung_gaji_lembur(self, datang, pulang):
    return self.hitung_jam_lembur(datang, pulang) * self.hitung_lembur()

  def hitung_gaji_total(self, datang, pulang):
    return self.hitung_gaji_harian() + self.hitung_gaji_lembur(datang, pulang)

  def hitung_status(self, datang, pulang):
    lama = self.hitung_lama_kerja(datang, pulang)
    if lama.konvert_detik() < 8 * 3600:
      return "peringatan"
    return "ok"

  def format_ribuan(self, angka):
    return f"{angka:,}".replace(",", ".")

  def format_waktu(self, waktu):
    return f"{waktu.get_jam():02d}:{waktu.get_menit():02d}:{waktu.get_detik():02d}"

  def cetak_pegawai(self, datang, pulang, no):
    lama_kerja = self.hitung_lama_kerja(datang, pulang)
    print(
        f"{no:<4}"
        f"{self._nip:<10}"
        f"{self._nama:<14}"
        f"{self._alamat:<20}"
        f"{self._gol:<5}"
        f"{self.format_waktu(datang):<10}"
        f"{self.format_waktu(pulang):<10}"
        f"{self.format_waktu(lama_kerja):<10}"
        f"{self.hitung_jam_lembur(datang, pulang):<12}"
        f"{self.format_ribuan(self.hitung_gaji_harian()):<15}"
        f"{self.format_ribuan(self.hitung_gaji_lembur(datang, pulang)):<12}"
        f"{self.format_ribuan(self.hitung_gaji_total(datang, pulang)):<15}"
        f"{self.hitung_status(datang, pulang):<12}"
    )


class QueuePegawai:
  def __init__(self):
    self._data = [Pegawai() for _ in range(10)]
    self._waktu_datang = [Waktu() for _ in range(10)]
    self._waktu_pulang = [Waktu() for _ in range(10)]
    self._jumlah = 0

  def get_jumlah(self):
    return self._jumlah

  def kosong(self):
    return self._jumlah == 0

  def get_pegawai(self, index):
    return self._data[index]

  def get_waktu_datang(self, index):
    return self._waktu_datang[index]

  def get_waktu_pulang(self, index):
    return self._waktu_pulang[index]

  def enqueue(self, pegawai, datang, pulang):
    if self._jumlah >= 10:
      print("Antrean pegawai penuh!")
      return
    self._data[self._jumlah] = pegawai
    self._waktu_datang[self._jumlah] = datang
    self._waktu_pulang[self._jumlah] = pulang
    self._jumlah += 1
    print("Data pegawai berhasil ditambahkan ke antrean.")

  def dequeue(self):
    if self.kosong():
      print("Antrean pegawai kosong! Tidak ada data yang bisa dihapus.")
      return
    print(f"Pegawai yang dikeluarkan dari antrean: {self._data[0].get_nama()} (NIP: {self._data[0].get_nip()})")
    for i in range(self._jumlah - 1):
      self._data[i] = self._data[i + 1]
      self._waktu_datang[i] = self._waktu_datang[i + 1]
      self._waktu_pulang[i] = self._waktu_pulang[i + 1]
    self._jumlah -= 1
    print("Dequeue berhasil.")

  def lihat_front(self):
    if self.kosong():
      print("Antrean pegawai kosong!")
      return
    print(f"Data paling depan: {self._data[0].get_nama()} | NIP: {self._data[0].get_nip()} | Golongan: {self._data[0].get_gol()}")

  def hitung_gaji_pada_index(self, index):
    return self._data[index].hitung_gaji_total(self._waktu_datang[index], self._waktu_pulang[index])

  def searching(self, cari_nip):
    if self.kosong():
      print("Antrean pegawai masih kosong.")
      return
    for i in range(self._jumlah):
      if self._data[i].get_nip() == cari_nip:
        print("\nData pegawai ditemukan!")
        print(
            f"{'No':<4}{'NIP':<10}{'Nama':<14}{'Alamat':<20}{'Gol':<5}"
            f"{'Datang':<10}{'Pulang':<10}{'Lama':<10}{'Jam Lembur':<12}"
            f"{'Gaji Harian':<15}{'Lembur':<12}{'Total':<15}{'Status':<12}"
        )
        print("-" * 180)
        self._data[i].cetak_pegawai(self._waktu_datang[i], self._waktu_pulang[i], i + 1)
        return
    print(f"Pegawai dengan NIP {cari_nip} tidak ditemukan.")

  def tampilkan(self):
    if self.kosong():
      print("Antrean pegawai masih kosong.")
      return
    print("\n================ DAFTAR ANTREAN PEGAWAI ================")
    print(
        f"{'No':<4}{'NIP':<10}{'Nama':<14}{'Alamat':<20}{'Gol':<5}"
        f"{'Datang':<10}{'Pulang':<10}{'Lama':<10}{'Jam Lembur':<12}"
        f"{'Gaji Harian':<15}{'Lembur':<12}{'Total':<15}{'Status':<12}"
    )
    print("-" * 180)
    total_semua = 0
    tertinggi = self.hitung_gaji_pada_index(0)
    terendah = tertinggi
    nama_tertinggi = self._data[0].get_nama()
    nama_terendah = nama_tertinggi
    format_helper = Pegawai()

    for i in range(self._jumlah):
      self._data[i].cetak_pegawai(self._waktu_datang[i], self._waktu_pulang[i], i + 1)
      gaji = self.hitung_gaji_pada_index(i)
      total_semua += gaji
      if gaji > tertinggi:
        tertinggi = gaji
        nama_tertinggi = self._data[i].get_nama()
      if gaji < terendah:
        terendah = gaji
        nama_terendah = self._data[i].get_nama()

    print("-" * 180)
    rata_rata = int(total_semua / self._jumlah + 0.5)
    print(f"Jumlah pegawai  : {self._jumlah}")
    print(f"Rata-rata gaji  : Rp {format_helper.format_ribuan(rata_rata)}")
    print(f"Gaji tertinggi  : Rp {format_helper.format_ribuan(tertinggi)} - {nama_tertinggi}")
    print(f"Gaji terendah   : Rp {format_helper.format_ribuan(terendah)} - {nama_terendah}")


class Orang:
  def __init__(self, nama=""):
    self._nama = nama

  def get_nama(self):
    return self._nama

  def set_nama(self, nama):
    self._nama = nama


class Kendaraan:
  def __init__(self, nomor="", nama="", nip="", status="Umum", masuk=None, keluar=None):
    self._nomor_polisi = nomor
    self._nip = nip
    self._status = status
    self._pemilik = Orang(nama)
    self._waktu_masuk = masuk if masuk is not None else Waktu()
    self._waktu_keluar = keluar if keluar is not None else Waktu()

  def get_nomor_polisi(self):
    return self._nomor_polisi

  def get_status(self):
    return self._status

  def hitung_lama_detik(self):
    awal = self._waktu_masuk.konvert_detik()
    akhir = self._waktu_keluar.konvert_detik()
    if akhir < awal:
      akhir += 24 * 3600
    return akhir - awal

  def set_kendaraan(self, nomor, nama, nip, status, masuk, keluar):
    self._nomor_polisi = nomor
    self._pemilik.set_nama(nama)
    self._nip = nip
    self._status = status
    self._waktu_masuk = masuk
    self._waktu_keluar = keluar

  def input_data_dasar(self):
    self._nomor_polisi = input("Nomor polisi: ")
    while True:
      try:
        pengguna = int(input("Jenis pengguna (1. Umum  2. Pegawai): "))
        if 1 <= pengguna <= 2:
          break
        print("Pilihan tidak valid!")
      except ValueError:
        print("Masukkan angka yang valid.")

    if pengguna == 2:
      self._status = "Pegawai"
      self._pemilik.set_nama(input("Nama pegawai: "))
      self._nip = input("NIP pegawai: ")
    else:
      self._status = "Umum"
      self._pemilik.set_nama("")
      self._nip = ""

  def get_jenis(self):
    raise NotImplementedError

  def cetak_karakteristik(self):
    raise NotImplementedError

  def hitung_biaya(self, lama_detik, pegawai):
    raise NotImplementedError

  def input_kendaraan(self):
    raise NotImplementedError

  def cetak_data(self, no):
    format_helper = Pegawai()
    identitas = f"{self._pemilik.get_nama()}/{self._nip}" if self._status == "Pegawai" else "-"
    detik = self.hitung_lama_detik()
    lama = f"{detik // 3600}j {(detik % 3600) // 60}m"
    print(
        f"{no:<4}{self._nomor_polisi:<12}{self.get_jenis():<10}"
        f"{self._status:<12}{identitas:<18}"
        f"{format_helper.format_waktu(self._waktu_masuk):<10}"
        f"{format_helper.format_waktu(self._waktu_keluar):<10}"
        f"{lama:<12}"
        f"Rp {format_helper.format_ribuan(self.hitung_biaya(detik, self._status == 'Pegawai')):<12} ",
        end="",
    )
    self.cetak_karakteristik()
    print()


class Mobil(Kendaraan):
  def __init__(self, nomor="", nama="", nip="", status="Umum", masuk=None, keluar=None, pintu=4):
    super().__init__(nomor, nama, nip, status, masuk, keluar)
    self._jumlah_pintu = pintu

  def set_mobil(self, nomor, nama, nip, status, masuk, keluar, pintu):
    self.set_kendaraan(nomor, nama, nip, status, masuk, keluar)
    self._jumlah_pintu = pintu

  def input_kendaraan(self):
    self.input_data_dasar()
    while True:
      try:
        self._jumlah_pintu = int(input("Jumlah pintu mobil: "))
        if 2 <= self._jumlah_pintu <= 6:
          break
        print("Jumlah pintu harus 2-6!")
      except ValueError:
        print("Masukkan angka yang valid.")
    print("-- Waktu masuk --")
    self._waktu_masuk.input_waktu()
    print("-- Waktu keluar --")
    self._waktu_keluar.input_waktu()

  def get_jenis(self):
    return "Mobil"

  def cetak_karakteristik(self):
    print(f"Jumlah pintu: {self._jumlah_pintu}", end="")

  def hitung_biaya(self, lama_detik, pegawai):
    if pegawai:
      return ((lama_detik + 86400 - 1) // 86400) * 6000
    return ((lama_detik + 3600 - 1) // 3600) * 3000


class Truk(Kendaraan):
  def __init__(self, nomor="", nama="", nip="", status="Umum", masuk=None, keluar=None, roda=6):
    super().__init__(nomor, nama, nip, status, masuk, keluar)
    self._jumlah_roda = roda

  def set_truk(self, nomor, nama, nip, status, masuk, keluar, roda):
    self.set_kendaraan(nomor, nama, nip, status, masuk, keluar)
    self._jumlah_roda = roda

  def input_kendaraan(self):
    self.input_data_dasar()
    while True:
      try:
        self._jumlah_roda = int(input("Jumlah roda truk: "))
        if 4 <= self._jumlah_roda <= 18:
          break
        print("Jumlah roda harus 4-18!")
      except ValueError:
        print("Masukkan angka yang valid.")
    print("-- Waktu masuk --")
    self._waktu_masuk.input_waktu()
    print("-- Waktu keluar --")
    self._waktu_keluar.input_waktu()

  def get_jenis(self):
    return "Truk"

  def cetak_karakteristik(self):
    print(f"Jumlah roda: {self._jumlah_roda}", end="")

  def hitung_biaya(self, lama_detik, pegawai):
    return ((lama_detik + 3600 - 1) // 3600) * 5000


class Motor(Kendaraan):
  def __init__(self, nomor="", nama="", nip="", status="Umum", masuk=None, keluar=None, tak=4):
    super().__init__(nomor, nama, nip, status, masuk, keluar)
    self._jumlah_tak = tak

  def set_motor(self, nomor, nama, nip, status, masuk, keluar, tak):
    self.set_kendaraan(nomor, nama, nip, status, masuk, keluar)
    self._jumlah_tak = tak

  def input_kendaraan(self):
    self.input_data_dasar()
    while True:
      try:
        self._jumlah_tak = int(input("Jenis mesin motor (2 atau 4 tak): "))
        if self._jumlah_tak in (2, 4):
          break
        print("Isi 2 atau 4!")
      except ValueError:
        print("Masukkan angka yang valid.")
    print("-- Waktu masuk --")
    self._waktu_masuk.input_waktu()
    print("-- Waktu keluar --")
    self._waktu_keluar.input_waktu()

  def get_jenis(self):
    return "Motor"

  def cetak_karakteristik(self):
    print(f"Jenis mesin: {self._jumlah_tak}-tak", end="")

  def hitung_biaya(self, lama_detik, pegawai):
    if pegawai:
      return ((lama_detik + 86400 - 1) // 86400) * 3000
    return ((lama_detik + 3600 - 1) // 3600) * 2000

class QueueParkir:
  def __init__(self):
    self._kendaraan = [None for _ in range(10)]
    self._jumlah = 0

  def kosong(self):
    return self._jumlah == 0

  def enqueue(self, data):
    if self._jumlah >= 10:
      print("Antrean parkir penuh!")
      return
    self._kendaraan[self._jumlah] = data
    self._jumlah += 1
    print("Kendaraan berhasil ditambahkan ke antrean parkir.")

  def dequeue(self):
    if self.kosong():
      print("Antrean parkir kosong! Tidak ada kendaraan yang bisa dikeluarkan.")
      return
    print(f"Kendaraan keluar: {self._kendaraan[0].get_nomor_polisi()} - {self._kendaraan[0].get_jenis()}")
    for i in range(self._jumlah - 1):
      self._kendaraan[i] = self._kendaraan[i + 1]
    self._jumlah -= 1
    self._kendaraan[self._jumlah] = None
    print("Dequeue berhasil.")

  def lihat_front(self):
    if self.kosong():
      print("Antrean parkir kosong!")
      return
    print(f"Kendaraan paling depan: {self._kendaraan[0].get_jenis()} | Nomor polisi: {self._kendaraan[0].get_nomor_polisi()} | Pengguna: {self._kendaraan[0].get_status()}")

  def searching(self, cari_nomor):
    if self.kosong():
      print("Antrean parkir masih kosong.")
      return
    for i in range(self._jumlah):
      if self._kendaraan[i].get_nomor_polisi() == cari_nomor:
        print("\nData kendaraan ditemukan!")
        print(
            f"{'No':<4}{'No Polisi':<12}{'Jenis':<10}{'Pengguna':<12}"
            f"{'Nama/NIP':<18}{'Masuk':<10}{'Keluar':<10}{'Lama':<12}"
            f"{'Biaya':<15}Karakteristik"
        )
        print("-" * 125)
        self._kendaraan[i].cetak_data(i + 1)
        return
    print(f"Kendaraan dengan nomor polisi {cari_nomor} tidak ditemukan.")

  def tampilkan(self):
    if self.kosong():
      print("Antrean parkir masih kosong.")
      return
    print("\n================ LAPORAN ANTREAN PARKIR ================")
    print(
        f"{'No':<4}{'No Polisi':<12}{'Jenis':<10}{'Pengguna':<12}"
        f"{'Nama/NIP':<18}{'Masuk':<10}{'Keluar':<10}{'Lama':<12}"
        f"{'Biaya':<15}Karakteristik"
    )
    print("-" * 125)
    total = 0
    for i in range(self._jumlah):
      self._kendaraan[i].cetak_data(i + 1)
      total += self._kendaraan[i].hitung_biaya(
          self._kendaraan[i].hitung_lama_detik(),
          self._kendaraan[i].get_status() == "Pegawai",
      )
    print("-" * 125)
    format_helper = Pegawai()
    print(f"Jumlah kendaraan : {self._jumlah}")
    print(f"Total pendapatan  : Rp {format_helper.format_ribuan(total)}")


class Menu:
  def __init__(self):
    self._pilihan = 0
    self._antrean_pegawai = QueuePegawai()
    self._antrean_parkir = QueueParkir()

  def input_pegawai(self):
    data = Pegawai()
    datang = Waktu()
    pulang = Waktu()
    data.input_pegawai()
    print("\n=== WAKTU DATANG ===")
    datang.input_waktu()
    print("\n=== WAKTU PULANG ===")
    pulang.input_waktu()
    self._antrean_pegawai.enqueue(data, datang, pulang)

  def input_kendaraan(self):
    while True:
      try:
        jenis = int(input("Jenis kendaraan (1. Mobil  2. Truk  3. Motor): "))
        if 1 <= jenis <= 3:
          break
        print("Pilihan tidak valid!")
      except ValueError:
        print("Masukkan angka yang valid.")

    if jenis == 1:
      baru = Mobil()
    elif jenis == 2:
      baru = Truk()
    else:
      baru = Motor()
    baru.input_kendaraan()
    self._antrean_parkir.enqueue(baru)

  def menu_utama(self):
    while True:
      print("\n========== MENU UTAMA ==========")
      print("1. Program Pegawai")
      print("2. Program Parkir")
      print("3. Keluar")
      try:
        self._pilihan = int(input("Pilih menu: "))
      except ValueError:
        print("Masukkan angka yang valid.")
        continue

      if self._pilihan == 1:
        self.menu_pegawai()
      elif self._pilihan == 2:
        self.menu_parkir()
      elif self._pilihan == 3:
        print("Program selesai.")
        break
      else:
        print("Pilihan tidak tersedia!")

  def menu_pegawai(self):
    while True:
      print("\n========== QUEUE PEGAWAI ==========")
      print("1. Enqueue (Tambah Pegawai)")
      print("2. Dequeue (Hapus Pegawai Terdepan)")
      print("3. Tampilkan Antrean dan Laporan Gaji")
      print("4. Lihat Front")
      print("5. Searching Pegawai (berdasarkan NIP)")
      print("6. Kembali ke Menu Utama")
      try:
        pilih = int(input("Pilih menu: "))
      except ValueError:
        print("Masukkan angka yang valid.")
        continue

      if pilih == 1:
        self.input_pegawai()
      elif pilih == 2:
        self._antrean_pegawai.dequeue()
      elif pilih == 3:
        self._antrean_pegawai.tampilkan()
      elif pilih == 4:
        self._antrean_pegawai.lihat_front()
      elif pilih == 5:
        nip = input("Masukkan NIP pegawai yang dicari: ")
        self._antrean_pegawai.searching(nip)
      elif pilih == 6:
        print("Kembali ke Menu Utama...")
        break
      else:
        print("Pilihan tidak tersedia!")

  def menu_parkir(self):
    while True:
      print("\n========== QUEUE PARKIR ==========")
      print("1. Enqueue (Kendaraan Masuk)")
      print("2. Dequeue (Kendaraan Keluar)")
      print("3. Tampilkan Antrean dan Laporan Parkir")
      print("4. Lihat Front")
      print("5. Searching Kendaraan (berdasarkan nomor polisi)")
      print("6. Kembali ke Menu Utama")
      try:
        pilih = int(input("Pilih menu: "))
      except ValueError:
        print("Masukkan angka yang valid.")
        continue

      if pilih == 1:
        self.input_kendaraan()
      elif pilih == 2:
        self._antrean_parkir.dequeue()
      elif pilih == 3:
        self._antrean_parkir.tampilkan()
      elif pilih == 4:
        self._antrean_parkir.lihat_front()
      elif pilih == 5:
        nomor = input("Masukkan nomor polisi yang dicari: ")
        self._antrean_parkir.searching(nomor)
      elif pilih == 6:
        print("Kembali ke Menu Utama...")
        break
      else:
        print("Pilihan tidak tersedia!")


if __name__ == "__main__":
  menu = Menu()
  menu.menu_utama()