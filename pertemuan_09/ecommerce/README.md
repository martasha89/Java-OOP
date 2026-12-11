# Studi Kasus Pertemuan 09 — Sistem Produk E-Commerce

Menerapkan pewarisan dari superclass `Produk` ke tiga kategori produk berbeda, termasuk penggunaan `java.time.LocalDate` untuk tanggal kedaluwarsa makanan.

## Daftar File
- `Produk.java` — Superclass (`nama`, `harga`, `stok`).
- `Elektronik.java` — Subclass dengan tambahan lama `garansi`.
- `Makanan.java` — Subclass dengan tambahan `tanggalKadaluarsa` (`LocalDate`).
- `Pakaian.java` — Subclass dengan tambahan `ukuran`.
- `Main.java` — Program utama interaktif untuk input dan tampilan detail produk.

## Cara Menjalankan
```bash
javac *.java
java Main
```
