/*
 * Soal 4 - Penggunaan throw dan throws
 */
public class Soal4 {
    public static void tarikSaldo(int saldo, int jumlah) throws Exception {
        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        }
        if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");
        }
        System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
    }

    public static void main(String[] args) {
        // Uji 1: Kasus gagal (saldo tidak mencukupi)
        try {
            tarikSaldo(50000, 100000);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Uji 2: Kasus gagal (jumlah <= 0)
        try {
            tarikSaldo(50000, 0);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Uji 3: Kasus berhasil
        try {
            tarikSaldo(50000, 20000);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
