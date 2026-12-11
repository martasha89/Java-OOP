/*
 * Soal 1 - Tebak Output (try, catch, finally)
 *
 * Output yang muncul di console:
 * A
 * C
 * D
 * E
 *
 * Penjelasan:
 * Baris "B" TIDAK tercetak karena perintah angka[3] melempar
 * ArrayIndexOutOfBoundsException (indeks valid hanya 0 sampai 2).
 * Eksekusi langsung melompat ke blok catch ("C"), kemudian blok finally ("D")
 * tetap dijalankan, lalu dilanjutkan ke baris setelah try-catch-finally ("E").
 */
public class Soal1 {
    public static void main(String[] args) {
        int[] angka = {10, 20, 30};
        try {
            System.out.println("A");
            System.out.println(angka[3]);
            System.out.println("B");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("C");
        } finally {
            System.out.println("D");
        }
        System.out.println("E");
    }
}
