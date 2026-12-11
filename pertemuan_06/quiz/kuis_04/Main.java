import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Kuis 4 (Opsional): Produk Elektronik ===");
        System.out.print("Nama Produk Elektronik : ");
        String nama = scanner.nextLine();
        System.out.print("Harga (Rp)             : ");
        double harga = scanner.nextDouble();
        System.out.print("Stok                   : ");
        int stok = scanner.nextInt();
        System.out.print("Garansi (bulan)        : ");
        int garansi = scanner.nextInt();

        Elektronik barang = new Elektronik(nama, harga, stok, garansi);

        System.out.println("\n--- Detail Produk Elektronik ---");
        barang.tampilkanInfo();

        scanner.close();
    }
}
