import java.util.Scanner;

public class LuasPersegiPanjang {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Hitung Luas Persegi Panjang ===");
        System.out.print("Masukkan panjang: ");
        double panjang = scanner.nextDouble();

        System.out.print("Masukkan lebar  : ");
        double lebar = scanner.nextDouble();

        double luas = panjang * lebar;
        System.out.printf("Luas persegi panjang = %.2f%n", luas);

        scanner.close();
    }
}
