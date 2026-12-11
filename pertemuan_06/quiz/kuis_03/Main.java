import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Kuis 3: Pengelolaan Data Produk ===");
        System.out.print("Nama Produk : ");
        String nama = scanner.nextLine();
        System.out.print("Harga (Rp)  : ");
        double harga = scanner.nextDouble();
        System.out.print("Stok Awal   : ");
        int stok = scanner.nextInt();

        Produk produk = new Produk(nama, harga, stok);

        int pilihan;
        do {
            System.out.println("\n--- Menu Produk ---");
            System.out.println("1. Tampilkan Informasi Produk");
            System.out.println("2. Tambah Stok");
            System.out.println("3. Kurangi Stok");
            System.out.println("4. Ubah Harga");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = scanner.nextInt();

            switch (pilihan) {
                case 1:
                    produk.tampilkanInfo();
                    break;
                case 2:
                    System.out.print("Jumlah stok masuk: ");
                    if (produk.tambahStok(scanner.nextInt())) {
                        System.out.println("Stok berhasil ditambahkan. Total stok: " + produk.getStok());
                    }
                    break;
                case 3:
                    System.out.print("Jumlah stok keluar: ");
                    if (produk.kurangiStok(scanner.nextInt())) {
                        System.out.println("Stok berhasil dikurangi. Sisa stok: " + produk.getStok());
                    }
                    break;
                case 4:
                    System.out.print("Harga baru (Rp): ");
                    produk.setHarga(scanner.nextDouble());
                    break;
                case 0:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 0);

        scanner.close();
    }
}
