import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Kuis 2: Enkapsulasi Rekening Bank ===");
        System.out.print("Nomor Rekening : ");
        String noRek = scanner.nextLine();
        System.out.print("Nama Pemilik   : ");
        String pemilik = scanner.nextLine();
        System.out.print("Saldo Awal (Rp): ");
        double saldoAwal = scanner.nextDouble();

        RekeningBank rekening = new RekeningBank(noRek, pemilik, saldoAwal);

        int menu;
        do {
            System.out.println("\n--- Menu Rekening ---");
            System.out.println("1. Lihat Informasi Rekening");
            System.out.println("2. Setor Tunai");
            System.out.println("3. Tarik Tunai");
            System.out.println("4. Uji Set Saldo");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            menu = scanner.nextInt();

            switch (menu) {
                case 1:
                    rekening.tampilkanInfo();
                    break;
                case 2:
                    System.out.print("Nominal setor (Rp): ");
                    if (rekening.setor(scanner.nextDouble())) {
                        System.out.printf("Setoran berhasil. Saldo kini: Rp %,.0f%n", rekening.getSaldo());
                    }
                    break;
                case 3:
                    System.out.print("Nominal tarik (Rp): ");
                    if (rekening.tarik(scanner.nextDouble())) {
                        System.out.printf("Penarikan berhasil. Saldo kini: Rp %,.0f%n", rekening.getSaldo());
                    }
                    break;
                case 4:
                    System.out.print("Masukkan saldo baru (Rp): ");
                    if (rekening.setSaldo(scanner.nextDouble())) {
                        System.out.printf("Saldo diperbarui menjadi: Rp %,.0f%n", rekening.getSaldo());
                    }
                    break;
                case 0:
                    System.out.println("Terima kasih.");
                    break;
                default:
                    System.out.println("Menu tidak dikenal.");
            }
        } while (menu != 0);

        scanner.close();
    }
}
