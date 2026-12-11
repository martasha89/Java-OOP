import java.util.InputMismatchException;
import java.util.Scanner;

/*
 * Soal 5 - Praktik Ngoding (Multi-catch + Loop + finally)
 */
public class Soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan bulat a: ");
                int a = sc.nextInt();

                System.out.print("Masukkan bilangan bulat b: ");
                int b = sc.nextInt();

                int hasil = a / b;
                System.out.println("Hasil pembagian " + a + " / " + b + " = " + hasil);
                break;
            } catch (InputMismatchException e) {
                System.out.println("Input tidak valid! Harus berupa bilangan bulat.");
                sc.nextLine(); // Membersihkan token invalid dari buffer Scanner
            } catch (ArithmeticException e) {
                System.out.println("Error: Tidak dapat membagi dengan nol (b = 0).");
            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        sc.close();
    }
}
