public class Barang {
    private static final double BATAS_DISKON = 500_000.0;
    private static final double PERSEN_DISKON = 0.10;

    private String kodeBarang;
    private String namaBarang;
    private double harga;
    private int stok;

    public Barang(String kodeBarang, String namaBarang, double harga, int stok) {
        if (!Double.isFinite(harga) || harga <= 0) {
            throw new IllegalArgumentException("Harga barang harus lebih dari 0.");
        }
        if (stok < 0) {
            throw new IllegalArgumentException("Stok awal tidak boleh negatif.");
        }
        this.kodeBarang = kodeBarang;
        this.namaBarang = namaBarang;
        this.harga = harga;
        this.stok = stok;
    }

    public String getKodeBarang() {
        return kodeBarang;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public double getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }

    public boolean tambahStok(int jumlah) {
        if (jumlah <= 0) {
            System.out.println("Jumlah penambahan stok harus lebih dari 0.");
            return false;
        }
        stok += jumlah;
        return true;
    }

    public boolean jualBarang(int jumlah) {
        if (jumlah <= 0) {
            System.out.println("Jumlah pembelian harus lebih dari 0.");
            return false;
        }
        if (jumlah > stok) {
            System.out.println("Transaksi ditolak: stok tidak mencukupi (tersedia " + stok + ").");
            return false;
        }
        stok -= jumlah;
        return true;
    }

    public double hitungSubtotal(int jumlah) {
        return harga * jumlah;
    }

    public double hitungDiskon(int jumlah) {
        double subtotal = hitungSubtotal(jumlah);
        return subtotal >= BATAS_DISKON ? subtotal * PERSEN_DISKON : 0.0;
    }

    public double hitungTotal(int jumlah) {
        return hitungSubtotal(jumlah) - hitungDiskon(jumlah);
    }

    public void tampilkanInfo() {
        System.out.println("Kode Barang : " + kodeBarang);
        System.out.println("Nama Barang : " + namaBarang);
        System.out.printf("Harga       : Rp %,.0f%n", harga);
        System.out.println("Stok        : " + stok + " unit");
    }
}
