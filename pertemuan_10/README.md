# Pertemuan 10 — Polymorphism

Membahas konsep **Polymorphism** (*runtime polymorphism*, *dynamic dispatch*, array polimorfik `Animal[]`, dan *method overriding*) menggunakan studi kasus klasifikasi hewan berdasarkan jenis makanannya.

## Struktur & Daftar File

| File / Folder | Deskripsi |
|---|---|
| [dokumen/](./dokumen/) | Slide materi `Week 10 -  Polymorphism.pptx` |
| `Animal.java` | Superclass hewan (atribut umum, validasi jumlah input minimal 2, method dasar `tampilkanInfo`, `makan`, `aktivitasKhusus`) |
| `Herbivora.java` | Subclass hewan pemakan tumbuhan dengan atribut tambahan `pakanUtama` |
| `Karnivora.java` | Subclass hewan pemakan daging dengan atribut tambahan `kecepatanLari` |
| `Omnivora.java` | Subclass hewan pemakan segala dengan atribut tambahan `jumlahJenisPakan` |
| `Main.java` | Program utama interaktif yang menyimpan berbagai subclass dalam array polimorfik `Animal[]` |

## Cara Menjalankan

```bash
javac *.java
java Main
```
