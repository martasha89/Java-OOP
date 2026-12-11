import java.util.Scanner;

public class Mahasiswa {
    private String nim;
    private String nama;
    private double nilaiTugas;
    private double nilaiUTS;
    private double nilaiUAS;

    public Mahasiswa(String nim, String nama, double nilaiTugas, double nilaiUTS, double nilaiUAS) {
        this.nim = nim;
        this.nama = nama;
        setNilaiTugas(nilaiTugas);
        setNilaiUTS(nilaiUTS);
        setNilaiUAS(nilaiUAS);
    }

    public String getNim() {
        return nim;
    }

    public String getNama() {
        return nama;
    }

    public double getNilaiTugas() {
        return nilaiTugas;
    }

    public void setNilaiTugas(double nilaiTugas) {
        if (nilaiValid(nilaiTugas)) {
            this.nilaiTugas = nilaiTugas;
        } else {
            System.out.println("Peringatan: nilai tugas harus berada pada rentang 0-100.");
        }
    }

    public double getNilaiUTS() {
        return nilaiUTS;
    }

    public void setNilaiUTS(double nilaiUTS) {
        if (nilaiValid(nilaiUTS)) {
            this.nilaiUTS = nilaiUTS;
        } else {
            System.out.println("Peringatan: nilai UTS harus berada pada rentang 0-100.");
        }
    }

    public double getNilaiUAS() {
        return nilaiUAS;
    }

    public void setNilaiUAS(double nilaiUAS) {
        if (nilaiValid(nilaiUAS)) {
            this.nilaiUAS = nilaiUAS;
        } else {
            System.out.println("Peringatan: nilai UAS harus berada pada rentang 0-100.");
        }
    }

    private static boolean nilaiValid(double nilai) {
        return Double.isFinite(nilai) && nilai >= 0 && nilai <= 100;
    }

    public double hitungNilaiAkhir() {
        return (nilaiTugas * 0.30) + (nilaiUTS * 0.30) + (nilaiUAS * 0.40);
    }

    public String tentukanStatus() {
        return hitungNilaiAkhir() >= 60.0 ? "LULUS" : "TIDAK LULUS";
    }

    public void tampilkanLaporan() {
        System.out.println("\n=== Hasil Penilaian Mahasiswa ===");
        System.out.println("NIM         : " + nim);
        System.out.println("Nama        : " + nama);
        System.out.printf("Nilai Tugas : %.2f%n", nilaiTugas);
        System.out.printf("Nilai UTS   : %.2f%n", nilaiUTS);
        System.out.printf("Nilai UAS   : %.2f%n", nilaiUAS);
        System.out.printf("Nilai Akhir : %.2f%n", hitungNilaiAkhir());
        System.out.println("Status      : " + tentukanStatus());
    }

    private static double inputNilaiValid(Scanner scanner, String label) {
        while (true) {
            System.out.print(label + " (0-100): ");
            try {
                double nilai = Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
                if (nilaiValid(nilai)) {
                    return nilai;
                }
                System.out.println("Nilai tidak valid. Masukkan angka antara 0 sampai 100.");
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Soal 2: Pengelolaan Nilai Mahasiswa ===");
        System.out.print("NIM  : ");
        String nim = scanner.nextLine();
        System.out.print("Nama : ");
        String nama = scanner.nextLine();

        double tugas = inputNilaiValid(scanner, "Nilai Tugas");
        double uts = inputNilaiValid(scanner, "Nilai UTS");
        double uas = inputNilaiValid(scanner, "Nilai UAS");

        Mahasiswa mhs = new Mahasiswa(nim, nama, tugas, uts, uas);
        mhs.tampilkanLaporan();

        scanner.close();
    }
}
