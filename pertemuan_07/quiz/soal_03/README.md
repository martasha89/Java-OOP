# Soal 03 — Sistem Transaksi Penjualan

Aplikasi kasir mini berbasis menu interaktif untuk mengelola stok barang, memproses penjualan, memberikan diskon **10%** jika subtotal `>= Rp500.000`, dan mencetak struk.

## Daftar File
- `Barang.java` — Model barang (`kodeBarang`, `namaBarang`, `harga`, `stok`), `tambahStok()`, `jualBarang()`, dan perhitungan diskon/total.
- `Toko.java` — Program utama dengan menu interaktif dan pencetak struk transaksi.

## Cara Menjalankan
```bash
javac *.java
java Toko
```
