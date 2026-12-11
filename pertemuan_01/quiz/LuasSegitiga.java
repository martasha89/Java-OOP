import java.util.Scanner;

public class LuasSegitiga {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Hitung Luas Segitiga ===");
        System.out.print("Masukkan panjang alas   : ");
        double alas = scanner.nextDouble();

        System.out.print("Masukkan tinggi segitiga: ");
        double tinggi = scanner.nextDouble();

        double luas = 0.5 * alas * tinggi;
        System.out.printf("Luas segitiga = %.2f%n", luas);

        scanner.close();
    }
}
