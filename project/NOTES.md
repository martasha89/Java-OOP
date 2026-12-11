# Catatan Fungsi Kode — Tracking Olahraga (Struktur 2 File)

Proyek dipecah menjadi 2 file ringkas yang mencakup seluruh konsep **PBO Pertemuan 2 s.d. 11**:

1. **[Olahraga.java](./Olahraga.java)** — Khusus **model / enkapsulasi**, inheritance, method overriding, dan validasi `throw`/`throws`.
2. **[TrackingOlahraga.java](./TrackingOlahraga.java)** — Khusus **menjalankan program (`main`)**, menu interaktif, array polimorfik, statistik, dan **Exception Handling** (`try-catch`, multi-catch, `throw`/`throws`, `finally`).

---

## 1. Pemetaan Materi Pertemuan 2 – 11

| Pertemuan | Konsep PBO | Lokasi Penerapan |
| :--- | :--- | :--- |
| **P2** | Tipe data, `Scanner`, `Math`, `printf`, pembagian desimal | `durasi / 60.0` & `printf` di `Olahraga.java`; `Scanner`, `Math.max()`, `printf` di `TrackingOlahraga.java` |
| **P3** | `if / else if`, `switch-case` | `statusTarget()` & `switch` menu/olahraga di `TrackingOlahraga.java` |
| **P4–P5** | Method `void`, returning value, parameter, **rekursi** | `cetakHeader()` (`void`), `hitungKaloriDasar()` & `statusTarget()` (return), `totalKaloriRekursif()` (rekursi) |
| **P6** | Class, Object, Constructor, Encapsulation, Array of Objects, `while` | `Olahraga` (`private`, constructor, getter/setter); `Olahraga[] riwayat` & loop `while` di `TrackingOlahraga.java` |
| **P7** | `static` variable/method, *Call Frames* (Simple vs Reference) | `MAX_DATA`, `targetKalori`; Simple (`hitungKaloriDasar`); Reference (`catatOlahraga`, `tampilkanRingkasan`) |
| **P8** | Inheritance (`extends`, `super(...)`) | `Olahraga.Kardio extends Olahraga` & `Olahraga.Kekuatan extends Olahraga` di `Olahraga.java` |
| **P9** | `@Override`, `super.method()`, `java.time.LocalDate` | `@Override hitungKalori()` & `tampilkanDetail()`, `LocalDate.now()` di `Olahraga.java` |
| **P10** | Runtime Polymorphism (`Olahraga[]` + `for-each`), `protected`, validasi `static` | `protected getMet()` & `getBeratBadan()`; `for (Olahraga o : riwayat)` & `inputPositif()` di `TrackingOlahraga.java` |
| **P11** | **Exception Handling** (`try-catch`, multi-catch, `finally`, `throw`, `throws`) | Validasi `throw IllegalArgumentException` & `hitungKaloriPerMenit() throws ArithmeticException` di `Olahraga.java`; penanganan `InputMismatchException`, `ArrayIndexOutOfBoundsException`, `NullPointerException`, `catatOlahraga() throws Exception`, serta blok `finally` di `TrackingOlahraga.java` |

---

## 2. Fungsi Singkat Tiap File

### File 1: `Olahraga.java` (Enkapsulasi, Hierarki Kelas & Validasi Exception)
- **`Olahraga`** (Superclass): menyimpan atribut `private` (`nama`, `met`, `beratBadan`, `durasiMenit`, `tanggal`), constructor & setter bervalidasi `throw IllegalArgumentException`, getter (`public` & `protected`), method static `hitungKaloriDasar()`, `hitungKaloriPerMenit() throws ArithmeticException`, serta `hitungKalori()` & `tampilkanDetail()`.
- **`Olahraga.Kardio`**: subclass untuk Lari/Bersepeda, memvalidasi `jarakKm > 0` dan meng-override `hitungKalori()` + `tampilkanDetail()`.
- **`Olahraga.Kekuatan`**: subclass untuk Angkat Beban/Push-Up, memvalidasi `jumlahSet > 0` dan meng-override `hitungKalori()` + `tampilkanDetail()`.

### File 2: `TrackingOlahraga.java` (Khusus Menjalankan Program & Penanganan Error)
- **`cetakHeader()`**: menampilkan profil nama, berat badan, dan target kalori.
- **`statusTarget()`**: mengecek status pencapaian target (`TERCAPAI` / `SETENGAH JALAN` / `BELUM TERCAPAI`).
- **`totalKaloriRekursif()`**: menjumlahkan total kalori seluruh sesi secara rekursif.
- **`inputPositif()` & `inputBilanganBulat()`**: membaca input angka secara aman dengan `try-catch (InputMismatchException)` dan pembersihan buffer `Scanner` agar program tidak *crash* saat pengguna memasukkan huruf.
- **`catatOlahraga() throws Exception`**: melempar exception jika penyimpanan penuh, memilih jenis olahraga (1–4), menangkap `IllegalArgumentException`, dan menyimpannya ke array `riwayat[]`.
- **`tampilkanRingkasan()`**: mencetak semua sesi secara polimorfik (`for-each`), total kalori, kalori tertinggi (`Math.max`), dan status target.
- **`cekDetailSesi()`**: mengecek detail sesi dan rata-rata kalori per menit berdasarkan nomor indeks menggunakan **multi-catch** (`InputMismatchException`, `ArrayIndexOutOfBoundsException`, `NullPointerException | ArithmeticException`) serta blok **`finally`**.
- **`main()`**: menjalankan loop menu utama (1. Catat Olahraga, 2. Lihat Riwayat & Kalori, 3. Ubah Berat Badan, 4. Cek Detail Sesi, 5. Keluar) di dalam blok `try-finally` untuk memastikan `Scanner` selalu ditutup.

---

## 3. Cara Menjalankan

```bash
cd src/project
javac Olahraga.java TrackingOlahraga.java
java TrackingOlahraga
```
