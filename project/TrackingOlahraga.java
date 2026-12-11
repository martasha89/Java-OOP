import java.util.InputMismatchException; // [P11] Menangani input non-numerik
import java.util.Scanner;                // [P2] Input interaktif dari terminal

/*
 * FILE 2: TrackingOlahraga.java (Main / Runner Program)
 * Menjalankan menu aplikasi, menyimpan array polimorfik Olahraga[],
 * menghitung statistik kalori terbakar, serta menerapkan Exception Handling [P11].
 */
public class TrackingOlahraga {

    // [P7] Static variable milik class (target harian & batas kapasitas array)
    private static final int MAX_DATA = 10;
    private static double targetKalori = 500.0;

    // [P4] Method void berparameter: mencetak header profil pengguna
    public static void cetakHeader(String nama, double berat) {
        System.out.println("\n====================================================");
        System.out.printf(" TRACKING OLAHRAGA | %s (%.1f kg) | Target: %.0f kkal%n",
            nama, berat, targetKalori);
        System.out.println("====================================================");
    }

    // [P3 & P4] Method returning value + if-else: tentukan status target harian
    public static String statusTarget(double totalKalori) {
        if (totalKalori >= targetKalori) {
            return "TERCAPAI";
        } else if (totalKalori >= targetKalori * 0.5) {
            return "SETENGAH JALAN";
        } else {
            return "BELUM TERCAPAI";
        }
    }

    // [P4] Method rekursi: menjumlahkan total kalori seluruh sesi di array
    public static double totalKaloriRekursif(Olahraga[] riwayat, int idx, int count) {
        if (idx >= count) {
            return 0.0;
        }
        return riwayat[idx].hitungKalori() + totalKaloriRekursif(riwayat, idx + 1, count);
    }

    // [P10 & P11] Validasi input desimal > 0 dengan multi-catch (InputMismatchException & IllegalArgumentException)
    public static double inputPositif(Scanner sc, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double nilai = sc.nextDouble();
                sc.nextLine(); // Membersihkan sisa newline di buffer Scanner
                if (!Double.isFinite(nilai) || nilai <= 0) {
                    throw new IllegalArgumentException("Nilai harus lebih dari 0!");
                }
                return nilai;
            } catch (InputMismatchException e) {
                System.out.println("Input tidak valid! Harus berupa angka.");
                sc.nextLine(); // Membersihkan token salah dari buffer agar tidak infinite loop
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // [P11] Validasi input bilangan bulat untuk menu dengan try-catch InputMismatchException
    public static int inputBilanganBulat(Scanner sc, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int nilai = sc.nextInt();
                sc.nextLine();
                return nilai;
            } catch (InputMismatchException e) {
                System.out.println("Input tidak valid! Harus berupa bilangan bulat.");
                sc.nextLine();
            }
        }
    }

    // [P3, P7, P8, P11] Mencatat 1 sesi olahraga baru dengan deklarasi throws Exception
    public static int catatOlahraga(Olahraga[] riwayat, int count, Scanner sc, double berat) throws Exception {
        if (count >= MAX_DATA) {
            throw new Exception("Penyimpanan penuh (maksimal " + MAX_DATA + " sesi).");
        }

        System.out.println("\nPilih Olahraga: 1. Lari | 2. Bersepeda | 3. Angkat Beban | 4. Push-Up");
        int pilih = inputBilanganBulat(sc, "Pilihan (1-4): ");

        int durasi = (int) inputPositif(sc, "Durasi (menit): ");
        Olahraga sesi;

        try {
            // [P3] Switch-case membentuk objek subclass sesuai pilihan (Polimorfisme P10)
            switch (pilih) {
                case 1:
                    double jarakLari = inputPositif(sc, "Jarak lari (km): ");
                    sesi = new Olahraga.Kardio("Lari", 8.5, berat, durasi, jarakLari);
                    break;
                case 2:
                    double jarakSepeda = inputPositif(sc, "Jarak bersepeda (km): ");
                    sesi = new Olahraga.Kardio("Bersepeda", 6.5, berat, durasi, jarakSepeda);
                    break;
                case 3:
                    int setBeban = (int) inputPositif(sc, "Jumlah set: ");
                    sesi = new Olahraga.Kekuatan("Angkat Beban", 6.0, berat, durasi, setBeban);
                    break;
                case 4:
                    int setPushUp = (int) inputPositif(sc, "Jumlah set: ");
                    sesi = new Olahraga.Kekuatan("Push-Up", 5.5, berat, durasi, setPushUp);
                    break;
                default:
                    throw new IllegalArgumentException("Pilihan olahraga tidak tersedia (harus 1-4).");
            }

            riwayat[count] = sesi;
            System.out.println("Berhasil dicatat:");
            sesi.tampilkanDetail(); // [P10] Dynamic dispatch ke subclass
            return count + 1;
        } catch (IllegalArgumentException e) {
            System.out.println("Sesi dibatalkan: " + e.getMessage());
            return count;
        }
    }

    // [P2, P7, P10] Call Frames (Reference Variables) + Runtime Polymorphism (for-each)
    public static void tampilkanRingkasan(Olahraga[] riwayat, int count) {
        if (count == 0) {
            System.out.println("\nBelum ada olahraga yang dicatat.");
            return;
        }

        System.out.println("\n=== RIWAYAT OLAHRAGA ===");
        double kaloriTertinggi = 0.0;
        for (Olahraga o : riwayat) { // [P10] For-each pada array superclass Olahraga[]
            if (o != null) {
                o.tampilkanDetail(); // Memanggil versi @Override masing-masing subclass
                kaloriTertinggi = Math.max(kaloriTertinggi, o.hitungKalori()); // [P2] Math.max
            }
        }

        double total = totalKaloriRekursif(riwayat, 0, count); // [P4] Panggil rekursi
        System.out.println("----------------------------------------------------");
        System.out.printf("Total Kalori     : %.2f kkal%n", total);
        System.out.printf("Kalori Tertinggi : %.2f kkal%n", kaloriTertinggi);
        System.out.printf("Status Target    : %s%n", statusTarget(total));
    }

    // [P11] Fitur baru: Cek detail sesi berdasarkan indeks dengan multi-catch + finally
    public static void cekDetailSesi(Olahraga[] riwayat, int count, Scanner sc) {
        if (count == 0) {
            System.out.println("\nBelum ada sesi yang dapat dicek.");
            return;
        }

        try {
            System.out.print("\nMasukkan nomor sesi (1-" + count + "): ");
            int nomor = sc.nextInt();
            sc.nextLine();

            Olahraga sesi = riwayat[nomor - 1];
            if (sesi == null) {
                throw new NullPointerException("Data sesi pada nomor " + nomor + " belum terisi.");
            }

            System.out.println("=== DETAIL SESI KE-" + nomor + " ===");
            sesi.tampilkanDetail();
            System.out.printf("  Rata-rata kalori : %.2f kkal/menit%n", sesi.hitungKaloriPerMenit());
        } catch (InputMismatchException e) {
            System.out.println("Error: Nomor sesi harus berupa angka bulat.");
            sc.nextLine();
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Nomor sesi di luar kapasitas array (1-" + MAX_DATA + ").");
        } catch (NullPointerException | ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("--- Proses pengecekan sesi selesai ---");
        }
    }

    // [P2-P11] Titik masuk utama program dengan try-finally untuk menutup Scanner dengan aman
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            String nama;
            while (true) {
                System.out.print("Masukkan Nama Anda            : ");
                nama = sc.nextLine().trim();
                if (!nama.isEmpty()) {
                    break;
                }
                System.out.println("Nama tidak boleh kosong!");
            }

            double berat = inputPositif(sc, "Masukkan Berat Badan (kg)     : ");

            // [P6 & P10] Array of Objects bertipe superclass Olahraga[]
            Olahraga[] riwayat = new Olahraga[MAX_DATA];
            int count = 0;
            int menu = 0;

            // [P6] Loop menu utama menggunakan while
            while (menu != 5) {
                cetakHeader(nama, berat);
                System.out.println("1. Catat Olahraga");
                System.out.println("2. Lihat Riwayat & Kalori");
                System.out.println("3. Ubah Berat Badan");
                System.out.println("4. Cek Detail Sesi (Indeks)");
                System.out.println("5. Keluar");
                menu = inputBilanganBulat(sc, "Pilih menu (1-5): ");

                switch (menu) { // [P3] Switch-case menu
                    case 1:
                        try {
                            count = catatOlahraga(riwayat, count, sc, berat);
                        } catch (Exception e) {
                            System.out.println("Gagal mencatat sesi: " + e.getMessage());
                        }
                        break;
                    case 2:
                        tampilkanRingkasan(riwayat, count);
                        break;
                    case 3:
                        berat = inputPositif(sc, "Masukkan Berat Badan baru (kg): ");
                        break;
                    case 4:
                        cekDetailSesi(riwayat, count, sc);
                        break;
                    case 5:
                        System.out.println("Terima kasih, " + nama + "!");
                        break;
                    default:
                        System.out.println("Menu tidak tersedia.");
                }
            }
        } finally {
            sc.close();
        }
    }
}
