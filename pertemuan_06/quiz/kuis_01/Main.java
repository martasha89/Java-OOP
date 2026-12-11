import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Kuis 1: Enkapsulasi Data Mahasiswa ===");
        System.out.print("Masukkan Nama    : ");
        String nama = scanner.nextLine();
        System.out.print("Masukkan NIM     : ");
        String nim = scanner.nextLine();
        System.out.print("Masukkan Jurusan : ");
        String jurusan = scanner.nextLine();

        Mahasiswa mhs = new Mahasiswa(nama, nim, jurusan);

        System.out.println("\n--- Data Mahasiswa Tersimpan ---");
        mhs.tampilkanProfil();

        System.out.print("\nPerbarui Jurusan : ");
        String jurusanBaru = scanner.nextLine();
        mhs.setJurusan(jurusanBaru);

        System.out.println("\n--- Data Setelah Pembaruan ---");
        System.out.println("Nama    : " + mhs.getNama());
        System.out.println("NIM     : " + mhs.getNim());
        System.out.println("Jurusan : " + mhs.getJurusan());

        scanner.close();
    }
}
