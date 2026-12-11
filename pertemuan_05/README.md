# Pertemuan 05 — Encapsulation (Concept)

Membahas konsep dasar enkapsulasi (*information hiding*): mendeklarasikan atribut sebagai `private` serta menyediakan method `public` *setter* dan *getter* dengan validasi.

## Struktur & Daftar File

| File / Folder | Deskripsi |
|---|---|
| [dokumen/](./dokumen/) | Slide `Week 5-6 - Encapsulation (Concept).pptx` dan `5-6 Modul Praktikum - Encapsulation (Concept).pdf` |
| `EnkapsulasiDasar.java` | Contoh dasar atribut `private` (`nama`, `nim`) beserta getter dan setter |
| `LuasSegitiga.java` | Class terenkapsulasi untuk menghitung luas segitiga dengan validasi nilai positif |
| `PersegiPanjang.java` | Class terenkapsulasi untuk menghitung luas persegi panjang |
| `LuasLingkaran.java` | Class terenkapsulasi untuk menghitung luas lingkaran (`Math.PI * r^2`) |
| `Main.java` | Program utama yang menggabungkan ketiga bangun datar untuk menghitung luas daerah diarsir |

## Cara Menjalankan

```bash
javac *.java
java EnkapsulasiDasar
java Main
```
