# Project Kumulatif — Tracking Olahraga (P2–P11)

Aplikasi terminal Java **Tracking Olahraga** yang dikembangkan secara kumulatif dari **Pertemuan 02 hingga Pertemuan 11**.

## Daftar File

- `Olahraga.java` — Model terenkapsulasi (`Olahraga`), pewarisan (`Olahraga.Kardio` & `Olahraga.Kekuatan`), `@Override`, `LocalDate`, dan validasi `throw IllegalArgumentException` / `throws ArithmeticException`.
- `TrackingOlahraga.java` — Program utama berisi menu interaktif (5 menu), array polimorfik `Olahraga[]`, fungsi rekursif total kalori, serta penanganan eksepsi lengkap (`InputMismatchException`, `ArrayIndexOutOfBoundsException`, `NullPointerException`, `IllegalArgumentException`, `throw`/`throws`, dan `finally`).
- **[NOTES.md](./NOTES.md)** — Pemetaan detail setiap konsep Pertemuan 2 s.d. 11 beserta penjelasan fungsi tiap method.

## Cara Menjalankan

```bash
javac Olahraga.java TrackingOlahraga.java
java TrackingOlahraga
```
