public class Produk {
    private String namaProduk;
    private double harga;
    private int stok;

    public Produk(String namaProduk, double harga, int stok) {
        setNamaProduk(namaProduk);
        setHarga(harga);
        this.stok = Math.max(0, stok);
    }

    public String getNamaProduk() {
        return namaProduk;
    }

    public void setNamaProduk(String namaProduk) {
        if (namaProduk != null && !namaProduk.isBlank()) {
            this.namaProduk = namaProduk.trim();
        }
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        if (harga >= 0) {
            this.harga = harga;
        } else {
            System.out.println("Harga tidak boleh negatif.");
        }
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

    public boolean kurangiStok(int jumlah) {
        if (jumlah <= 0) {
            System.out.println("Jumlah pengurangan stok harus lebih dari 0.");
            return false;
        }
        if (jumlah > stok) {
            System.out.println("Stok tidak mencukupi. Stok tersedia: " + stok);
            return false;
        }
        stok -= jumlah;
        return true;
    }

    public void tampilkanInfo() {
        System.out.println("Nama Produk : " + namaProduk);
        System.out.printf("Harga       : Rp %,.0f%n", harga);
        System.out.println("Stok        : " + stok + " unit");
    }
}
