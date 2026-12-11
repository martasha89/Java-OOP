import java.util.Scanner;

public class KalkulatorMatematika {
    static double hitungPangkat(double basis, double eksponen) {
        return Math.pow(basis, eksponen);
    }

    static double hitungSisiMiring(double sisiA, double sisiB) {
        return Math.sqrt(Math.pow(sisiA, 2) + Math.pow(sisiB, 2));
    }

    static double hitungSelisihMutlak(double angka1, double angka2) {
        return Math.abs(angka1 - angka2);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Kalkulator Matematika Sederhana ===");
        System.out.print("Masukkan bilangan pertama (a): ");
        double a = scanner.nextDouble();

        System.out.print("Masukkan bilangan kedua   (b): ");
        double b = scanner.nextDouble();

        double hasilPangkat = hitungPangkat(a, b);
        double sisiMiring = hitungSisiMiring(a, b);
        double selisih = hitungSelisihMutlak(a, b);

        System.out.println("\n--- Hasil Perhitungan ---");
        System.out.printf("Penjumlahan (a + b)       : %.2f%n", (a + b));
        System.out.printf("Perkalian (a * b)         : %.2f%n", (a * b));
        System.out.printf("Selisih mutlak |a - b|    : %.2f%n", selisih);
        System.out.printf("Perpangkatan (a ^ b)      : %.2f%n", hasilPangkat);
        System.out.printf("Sisi miring sqrt(a^2+b^2) : %.2f%n", sisiMiring);
        System.out.printf("Pembulatan sisi miring    : %d%n", Math.round(sisiMiring));

        scanner.close();
    }
}
