import java.util.InputMismatchException;
import java.util.Scanner;

/*
 * Soal 3 - Cari dan Perbaiki Bug (Debugging)
 *
 * 2 Kesalahan pada kode asli:
 * 1. Urutan blok catch terbalik: catch (Exception e) ditulis sebelum
 *    catch (InputMismatchException e). Karena Exception adalah superclass,
 *    blok InputMismatchException menjadi unreachable (compile error).
 *    Perbaikan: letakkan catch (InputMismatchException e) terlebih dahulu.
 *
 * 2. Buffer Scanner tidak dibersihkan saat InputMismatchException terjadi:
 *    sc.nextInt() gagal tanpa membuang input non-angka dari buffer,
 *    sehingga loop while (true) terus membaca token yang sama (infinite loop).
 *    Perbaikan: panggil sc.nextLine() di dalam blok catch (InputMismatchException e).
 */
public class Soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();
                System.out.println("Umur: " + umur);
                break;
            } catch (InputMismatchException e) {
                System.out.println("Harus berupa angka!");
                sc.nextLine(); // Membersihkan input invalid dari buffer Scanner
            } catch (Exception e) {
                System.out.println("Terjadi error lain: " + e.getMessage());
                sc.nextLine();
            }
        }

        sc.close();
    }
}
