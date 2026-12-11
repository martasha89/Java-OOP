public class ReferenceDemo {
    static class Mahasiswa {
        String nama;

        Mahasiswa(String nama) {
            this.nama = nama;
        }
    }

    public static void main(String[] args) {
        // 1. Variabel primitif: nilai disalin secara terpisah di stack
        int a = 10;
        int b = a;
        b = 25;
        System.out.println("=== Variabel Primitif ===");
        System.out.println("a = " + a + ", b = " + b);

        // 2. Variabel referensi: kedua variabel menunjuk objek yang sama di heap
        Mahasiswa mhs1 = new Mahasiswa("Andi");
        Mahasiswa mhs2 = mhs1;
        mhs2.nama = "Budi";
        System.out.println("\n=== Berbagi Referensi Objek ===");
        System.out.println("mhs1.nama = " + mhs1.nama);
        System.out.println("mhs2.nama = " + mhs2.nama);

        // 3. Reassignment referensi ke objek baru di heap
        mhs2 = new Mahasiswa("Citra");
        System.out.println("\n=== Setelah mhs2 Menunjuk Objek Baru ===");
        System.out.println("mhs1.nama = " + mhs1.nama);
        System.out.println("mhs2.nama = " + mhs2.nama);

        // 4. Menghapus referensi (objek menjadi kandidat Garbage Collection)
        mhs1 = null;
        System.out.println("\n=== Deallocation (Kandidat Garbage Collector) ===");
        System.out.println("Referensi mhs1 kini bernilai: " + mhs1);
    }
}
