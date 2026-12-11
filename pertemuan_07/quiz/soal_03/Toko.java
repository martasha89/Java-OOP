import java.util.Scanner;

public class Toko {
    private static int bacaInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Masukkan bilangan bulat yang valid.");
            }
        }
    }

    private static double bacaDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double val = Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
                if (Double.isFinite(val)) {
                    return val;
                }
            } catch (NumberFormatException ignored) {
                // ulangi input
            }
            System.out.println("Masukkan angka yang valid.");
        }
    }

    private static void cetakStruk(Barang barang, int jumlah) {
        double subtotal = barang.hitungSubtotal(jumlah);
        double diskon = barang.hitungDiskon(jumlah);
        double totalBayar = barang.hitungTotal(jumlah);

        System.out.println("\n========== STRUK PENJUALAN ==========");
        System.out.println("Barang      : " + barang.getNamaBarang() + " (" + barang.getKodeBarang() + ")");
        System.out.printf("Harga Satuan: Rp %,.0f%n", barang.getHarga());
        System.out.println("Jumlah Beli : " + jumlah + " unit");
        System.out.printf("Subtotal    : Rp %,.0f%n", subtotal);
        System.out.printf("Diskon 10%%  : Rp %,.0f%n", diskon);
        System.out.printf("Total Bayar : Rp %,.0f%n", totalBayar);
        System.out.println("Sisa Stok   : " + barang.getStok() + " unit");
        System.out.println("=====================================");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Soal 3: Sistem Transaksi Penjualan ===");
        System.out.print("Kode Barang : ");
        String kode = scanner.nextLine();
        System.out.print("Nama Barang : ");
        String nama = scanner.nextLine();

        double harga;
        do {
            harga = bacaDouble(scanner, "Harga (Rp)  : ");
            if (harga <= 0) {
                System.out.println("Harga harus lebih dari 0.");
            }
        } while (harga <= 0);

        int stokAwal;
        do {
            stokAwal = bacaInt(scanner, "Stok Awal   : ");
            if (stokAwal < 0) {
                System.out.println("Stok awal tidak boleh negatif.");
            }
        } while (stokAwal < 0);

        Barang barang = new Barang(kode, nama, harga, stokAwal);

        int pilihan;
        do {
            System.out.println("\n--- Menu Toko ---");
            System.out.println("1. Lihat Informasi Barang");
            System.out.println("2. Tambah Stok Barang");
            System.out.println("3. Beli Barang");
            System.out.println("0. Keluar");
            pilihan = bacaInt(scanner, "Pilih menu: ");

            switch (pilihan) {
                case 1:
                    barang.tampilkanInfo();
                    break;
                case 2:
                    int tambahan = bacaInt(scanner, "Jumlah stok masuk: ");
                    if (barang.tambahStok(tambahan)) {
                        System.out.println("Stok diperbarui menjadi " + barang.getStok() + " unit.");
                    }
                    break;
                case 3:
                    int qty = bacaInt(scanner, "Jumlah barang dibeli: ");
                    if (barang.jualBarang(qty)) {
                        cetakStruk(barang, qty);
                    }
                    break;
                case 0:
                    System.out.println("Terima kasih telah bertransaksi.");
                    break;
                default:
                    System.out.println("Pilihan menu tidak tersedia.");
            }
        } while (pilihan != 0);

        scanner.close();
    }
}
