public class RekeningBank {
    private String nomorRekening;
    private String namaPemilik;
    private double saldo;

    public RekeningBank(String nomorRekening, String namaPemilik, double saldoAwal) {
        this.nomorRekening = nomorRekening;
        this.namaPemilik = namaPemilik;
        this.saldo = Math.max(0, saldoAwal);
    }

    public String getNomorRekening() {
        return nomorRekening;
    }

    public String getNamaPemilik() {
        return namaPemilik;
    }

    public double getSaldo() {
        return saldo;
    }

    public boolean setSaldo(double saldoBaru) {
        if (saldoBaru < 0) {
            System.out.println("Gagal: saldo tidak boleh bernilai negatif.");
            return false;
        }
        this.saldo = saldoBaru;
        return true;
    }

    public boolean setor(double nominal) {
        if (nominal <= 0) {
            System.out.println("Gagal: nominal setoran harus lebih dari 0.");
            return false;
        }
        saldo += nominal;
        return true;
    }

    public boolean tarik(double nominal) {
        if (nominal <= 0) {
            System.out.println("Gagal: nominal penarikan harus lebih dari 0.");
            return false;
        }
        if (nominal > saldo) {
            System.out.println("Gagal: saldo tidak mencukupi.");
            return false;
        }
        saldo -= nominal;
        return true;
    }

    public void tampilkanInfo() {
        System.out.println("No. Rekening : " + nomorRekening);
        System.out.println("Pemilik      : " + namaPemilik);
        System.out.printf("Saldo        : Rp %,.0f%n", saldo);
    }
}
