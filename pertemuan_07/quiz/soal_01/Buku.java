import java.util.Scanner;

public class Buku {
    private String judul;
    private String penulis;
    private int tahunTerbit;

    public Buku(String judul, String penulis, int tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }

    public String getJudul() {
        return judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public int getTahunTerbit() {
        return tahunTerbit;
    }

    public void tampilkanInfo() {
        System.out.println("Judul        : " + judul);
        System.out.println("Penulis      : " + penulis);
        System.out.println("Tahun Terbit : " + tahunTerbit);
    }

    private static Buku bacaBuku(Scanner scanner, int nomor) {
        System.out.println("\n--- Input Buku ke-" + nomor + " ---");
        System.out.print("Judul        : ");
        String judul = scanner.nextLine();
        System.out.print("Penulis      : ");
        String penulis = scanner.nextLine();
        System.out.print("Tahun Terbit : ");
        int tahun = Integer.parseInt(scanner.nextLine().trim());
        return new Buku(judul, penulis, tahun);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Soal 1: Sistem Informasi Buku ===");
        Buku buku1 = bacaBuku(scanner, 1);
        Buku buku2 = bacaBuku(scanner, 2);

        System.out.println("\n=== Daftar Informasi Buku ===");
        System.out.println("[Buku 1]");
        buku1.tampilkanInfo();
        System.out.println("\n[Buku 2]");
        buku2.tampilkanInfo();

        scanner.close();
    }
}
