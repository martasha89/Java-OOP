# Pertemuan 11 — Exception Handling

Membahas penanganan eksepsi (*exception handling*) di Java: blok `try-catch`, multi-catch, `finally`, pelontaran eksepsi dengan `throw`, dan deklarasi `throws`.

## Struktur Folder

- **[dokumen/](./dokumen/)** — Slide materi `Week 11 -  Exception Handling.pptx`.
- `Soal1.java` — Tebak output `try-catch-finally` (`A`, `C`, `D`, `E`; baris `"B"` dilewati karena `ArrayIndexOutOfBoundsException`).
- `Soal2.java` — Identifikasi & simulasi 4 jenis exception (`ArithmeticException`, `NullPointerException`, `NumberFormatException`, `ArrayIndexOutOfBoundsException`).
- `Soal3.java` — Perbaikan 2 bug debugging input umur (urutan `catch` `InputMismatchException` sebelum `Exception` dan pembersihan buffer `sc.nextLine()`).
- `Soal4.java` — Implementasi `tarikSaldo(int saldo, int jumlah) throws Exception` menggunakan `throw` dan uji `try-catch` dengan `e.getMessage()`.
- `Soal5.java` — Program pembagian `a / b` dengan `while (true)`, multi-catch (`InputMismatchException` & `ArithmeticException`), serta blok `finally`.

## Cara Menjalankan

```bash
javac *.java
java Soal1
java Soal2
java Soal3
java Soal4
java Soal5
```
