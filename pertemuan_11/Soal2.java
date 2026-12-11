/*
 * Soal 2 - Identifikasi Jenis Exception
 *
 * 1. int hasil = 15 / 0;                                 -> ArithmeticException
 * 2. String nama = null; System.out.println(nama.length()); -> NullPointerException
 * 3. int nilai = Integer.parseInt("sepuluh");            -> NumberFormatException
 * 4. int[] data = {1, 2}; System.out.println(data[5]);   -> ArrayIndexOutOfBoundsException
 */
public class Soal2 {
    public static void main(String[] args) {
        // 1. Pembagian bilangan bulat dengan nol
        try {
            int hasil = 15 / 0;
            System.out.println(hasil);
        } catch (ArithmeticException e) {
            System.out.println("1. " + e.getClass().getSimpleName() + " : " + e.getMessage());
        }

        // 2. Mengakses method pada referensi null
        try {
            String nama = null;
            System.out.println(nama.length());
        } catch (NullPointerException e) {
            System.out.println("2. " + e.getClass().getSimpleName() + " : " + e.getMessage());
        }

        // 3. Konversi String non-numerik ke integer
        try {
            int nilai = Integer.parseInt("sepuluh");
            System.out.println(nilai);
        } catch (NumberFormatException e) {
            System.out.println("3. " + e.getClass().getSimpleName() + " : " + e.getMessage());
        }

        // 4. Mengakses indeks array di luar batas
        try {
            int[] data = {1, 2};
            System.out.println(data[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("4. " + e.getClass().getSimpleName() + " : " + e.getMessage());
        }
    }
}
