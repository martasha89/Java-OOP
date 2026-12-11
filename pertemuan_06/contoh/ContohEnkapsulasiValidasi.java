public class ContohEnkapsulasiValidasi {
    static class AkunTabungan {
        private String nomorAkun;
        private String pemilik;
        private double saldo;

        public AkunTabungan(String nomorAkun, String pemilik, double saldoAwal) {
            this.nomorAkun = nomorAkun;
            this.pemilik = pemilik;
            setSaldo(saldoAwal);
        }

        public String getNomorAkun() {
            return nomorAkun;
        }

        public String getPemilik() {
            return pemilik;
        }

        public double getSaldo() {
            return saldo;
        }

        public void setSaldo(double saldoBaru) {
            if (saldoBaru < 0) {
                System.out.println("Validasi gagal: saldo tidak boleh negatif (" + saldoBaru + ").");
                return;
            }
            this.saldo = saldoBaru;
        }

        public void tampilkanRingkasan() {
            System.out.println("Nomor Akun : " + nomorAkun);
            System.out.println("Pemilik    : " + pemilik);
            System.out.printf("Saldo      : Rp %,.0f%n", saldo);
        }
    }

    public static void main(String[] args) {
        AkunTabungan akun = new AkunTabungan("TAB-001", "Siti Rahma", 500_000);
        System.out.println("=== Data Awal ===");
        akun.tampilkanRingkasan();

        System.out.println("\n=== Uji Validasi Setter (Nilai Negatif) ===");
        akun.setSaldo(-150_000);
        System.out.printf("Saldo tetap aman: Rp %,.0f%n", akun.getSaldo());

        System.out.println("\n=== Pembaruan Saldo Valid ===");
        akun.setSaldo(750_000);
        akun.tampilkanRingkasan();
    }
}
