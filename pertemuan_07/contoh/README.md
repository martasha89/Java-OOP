# Contoh Program — Pertemuan 07 (Memory Management)

Kumpulan program demo dari slide Week 7 untuk mengamati kerja *call stack*, *call frame*, dan *heap*.

## Daftar File

| File | Konsep yang Didemonstrasikan |
|---|---|
| `CallStackDemo.java` | *Typical Calling Sequence* (`main` -> `m2` -> `m3` & `m4`) |
| `CallFrameDemo1.java` | *Call Frames – Simple Variables* melalui method `square(double n)` |
| `CallFrameDemo2.java` | *Call Frames – Reference Variables* melalui method `printAll(String, String, String)` |
| `Person.java` | Class model objek di heap (`name`, `age`, `toString()`) |
| `MemoryManagementDemo.java` | Demo gabungan calling sequence, simple variables, serta array & objek `Person` di heap |
| `ReferenceDemo.java` | Perbedaan salinan nilai primitif vs referensi objek, reassignment objek baru, dan `null` (kandidat GC) |

## Cara Menjalankan

```bash
javac *.java
java CallStackDemo
java CallFrameDemo1
java CallFrameDemo2
java MemoryManagementDemo
java ReferenceDemo
```
