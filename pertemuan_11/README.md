# Latihan Pertemuan 11: Exception Handling

Folder ini berisi jawaban dan implementasi Java untuk seluruh 5 soal Latihan Pertemuan 11.

## Ringkasan Soal & Pembahasan

### Soal 1 — Tebak Output (`Soal1.java`)
- **Output:**
  ```text
  A
  C
  D
  E
  ```
- **Penjelasan:** Baris `"B"` **tidak ikut tercetak** karena `angka[3]` melempar `ArrayIndexOutOfBoundsException` (array hanya memiliki indeks `0`–`2`). Program langsung melompat ke blok `catch` (`"C"`), lalu menjalankan blok `finally` (`"D"`), dan melanjutkan eksekusi ke `"E"`.

### Soal 2 — Identifikasi Jenis Exception (`Soal2.java`)
| No | Potongan Kode | Nama Class Exception |
|---|---|---|
| 1 | `int hasil = 15 / 0;` | `ArithmeticException` |
| 2 | `String nama = null; System.out.println(nama.length());` | `NullPointerException` |
| 3 | `int nilai = Integer.parseInt("sepuluh");` | `NumberFormatException` |
| 4 | `int[] data = {1, 2}; System.out.println(data[5]);` | `ArrayIndexOutOfBoundsException` |

### Soal 3 — Debugging Input Umur (`Soal3.java`)
Dua kesalahan yang diperbaiki:
1. **Urutan blok `catch` terbalik:** `catch (Exception e)` menangkap semua exception sehingga `catch (InputMismatchException e)` di bawahnya *unreachable* (error kompilasi). Diperbaiki dengan memindahkan `InputMismatchException` sebelum `Exception`.
2. **Buffer `Scanner` tidak dibersihkan:** saat input non-angka masuk, `sc.nextInt()` tidak mengonsumsi token salah tersebut sehingga memicu *infinite loop*. Diperbaiki dengan memanggil `sc.nextLine()` di dalam blok `catch`.

### Soal 4 — Penggunaan `throw` dan `throws` (`Soal4.java`)
Mengimplementasikan `tarikSaldo(int saldo, int jumlah) throws Exception` dengan validasi `jumlah <= 0` dan `jumlah > saldo`, lalu diuji dari `main()` di dalam blok `try-catch` dengan `e.getMessage()`.

### Soal 5 — Multi-catch + Loop + `finally` (`Soal5.java`)
Program pembagian `a / b` berbasis `Scanner` dengan `while (true)`, penanganan `InputMismatchException` dan `ArithmeticException`, serta blok `finally` yang selalu mencetak `--- Proses pengecekan selesai ---`.

## Cara Menjalankan
```bash
cd src/pertemuan_11
javac *.java
java Soal1
java Soal2
java Soal3
java Soal4
java Soal5
```
