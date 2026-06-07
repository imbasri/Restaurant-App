# Restaurant App

Aplikasi **Sistem Manajemen Restoran** berbasis Java (console) yang mengelola menu, pesanan, dan struk pelanggan dengan konsep **OOP** (inheritance, encapsulation, polymorphism) serta **I/O file**.

## Daftar Isi
- [Fitur](#fitur)
- [Struktur Proyek](#struktur-proyek)
- [Arsitektur & Konsep OOP](#arsitektur--konsep-oop)
- [Prasyarat](#prasyarat)
- [Cara Menjalankan](#cara-menjalankan)
- [Alur Program](#alur-program)
- [Format File](#format-file)
- [Penanganan Exception](#penanganan-exception)
- [Contoh Sesi](#contoh-sesi)

---

## Fitur
1. Tambah item menu (Makanan / Minuman / Diskon).
2. Tampilkan semua menu restoran.
3. Terima pesanan pelanggan.
4. Hitung total biaya (otomatis terapkan diskon).
5. Tampilkan struk ke layar **dan** simpan ke file teks.
6. Menu otomatis tersimpan ke file dan dimuat ulang saat program dijalankan lagi.
7. Keluar dari program.

## Struktur Proyek
```
Restaurant-App/
├── RestoranApp.java               # Entry point + loop menu utama
├── MenuItem.java                  # Kelas abstrak dasar
├── Makanan.java                   # Subclass MenuItem
├── Minuman.java                   # Subclass MenuItem
├── Diskon.java                    # Subclass MenuItem (kategori diskon)
├── Menu.java                      # Mengelola daftar MenuItem
├── Pesanan.java                   # Mengelola pesanan & hitung total
├── ItemTidakDitemukanException.java
├── menu_restoran.txt              # Persistensi menu
├── struk_pesanan.txt              # Riwayat struk pesanan
└── README.md
```

## Arsitektur & Konsep OOP

| Kelas | Peran | Hubungan |
|---|---|---|
| `MenuItem` | Kelas **abstrak** dengan atribut `nama`, `harga`, `kategori`; metode abstrak `tampilMenu()` | Superclass |
| `Makanan` | Tambahan atribut `jenisMakanan` | `extends MenuItem` |
| `Minuman` | Tambahan atribut `jenisMinuman` | `extends MenuItem` |
| `Diskon` | Tambahan atribut `diskonPersen`; metode `getHargaSetelahDiskon()` | `extends MenuItem` |
| `Menu` | Menyimpan `ArrayList<MenuItem>`; tambah & ambil item | Komposisi |
| `Pesanan` | Menyimpan item yang dipesan; hitung total dengan diskon | Komposisi |
| `ItemTidakDitemukanException` | Custom checked exception | `extends Exception` |
| `RestoranApp` | Driver: I/O file, loop menu, interaksi user | Main |

Konsep yang diimplementasikan:
- **Inheritance**: `Makanan`, `Minuman`, `Diskon` mewarisi `MenuItem`.
- **Encapsulation**: atribut `private`, akses via getter/setter.
- **Polymorphism**: `tampilMenu()` overridden tiap subclass; `instanceof` untuk perlakuan khusus `Diskon` saat hitung total & cetak struk.
- **Exception Handling**: lempar `ItemTidakDitemukanException` saat indeks pesanan di luar jangkauan.
- **I/O File**: `BufferedReader`/`PrintWriter` untuk baca-tulis `menu_restoran.txt` dan `struk_pesanan.txt`.
- **Control Flow**: `do-while` untuk loop menu, `switch-case` untuk pilih aksi.

## Prasyarat
- **JDK 8+** terpasang dan `javac`/`java` tersedia di `PATH`.
- Folder kerja berisi seluruh file `.java` di atas.

Cek versi:
```bash
java -version
javac -version
```

## Cara Menjalankan

### 1. Kompilasi
```bash
javac *.java
```

### 2. Jalankan
```bash
java RestoranApp
```

> **Catatan Windows (PowerShell):** bila `*.java` tidak di-resolve, gunakan:
> ```powershell
> javac RestoranApp.java MenuItem.java Makanan.java Minuman.java Diskon.java Menu.java Pesanan.java ItemTidakDitemukanException.java
> java RestoranApp
> ```

## Alur Program
Saat dijalankan:
1. `loadMenuDariFile()` membaca `menu_restoran.txt` (jika ada).
2. Tampilkan **Menu Utama** dengan 6 opsi.
3. Pengguna memilih nomor aksi; program memproses lalu kembali ke menu.
4. Memilih **5** akan cetak struk ke layar, append ke `struk_pesanan.txt`, lalu `resetPesanan()`.
5. Memilih **6** keluar dari program.
6. Setiap kali tambah item, menu otomatis disimpan ke `menu_restoran.txt`.

## Format File

### `menu_restoran.txt`
Dipisah `|`, satu item per baris:
```
Tipe|Nama|Harga|AtributTambahan
```
Contoh:
```
Makanan|Nasi Kebuli|20000.00|Betawi
Minuman|Jus Alpukat|12000.00|Dingin
Diskon|Menu10|10000.00|10.00
```

### `struk_pesanan.txt`
Append-only, satu struk per blok:
```
========== STRUK PESANAN ==========
Waktu: <timestamp>
<nama item> - Rp<harga> [(diskon X%) -> Rp<hargaSetelahDiskon>]
TOTAL BAYAR: Rp<total>
===================================
```

## Penanganan Exception
- Akses menu di luar jangkauan → `ItemTidakDitemukanException` dilempar dari `Menu.getMenuItemByIndex(int)` dan ditangani di `RestoranApp.terimaPesanan()` dengan pesan ramah.
- Kegagalan baca/tulis file → ditangani via `try-catch (IOException)`, program tetap berjalan dan menampilkan pesan kesalahan.

## Contoh Sesi
```
===== SISTEM MANAJEMEN RESTORAN =====
1. Tambah item ke menu
2. Tampilkan semua menu
3. Terima pesanan
4. Hitung total pesanan
5. Tampilkan struk & simpan
6. Keluar
Pilihan: 2

=== DAFTAR MENU RESTORAN ===
1. Makanan : Nasi Kebuli | Betawi | Rp20000.0
2. Minuman : Jus Alpukat | Dingin | Rp12000.0
3. Diskon : Menu10 | Hemat 10.0% | Harga asli Rp10000.0 -> Rp9000.0

Pilihan: 3
Pilih nomor menu yang ingin dipesan: 1
Nasi Kebuli ditambahkan ke pesanan.

Pilihan: 4
Total sementara pesanan: Rp20000.0

Pilihan: 5
========== STRUK PESANAN ==========
Nasi Kebuli - Rp20000.0
TOTAL BAYAR: Rp20000.0
===================================
Struk berhasil disimpan ke struk_pesanan.txt
```

## Lisensi
Proyek tugas kuliah — bebas digunakan untuk keperluan pembelajaran.
