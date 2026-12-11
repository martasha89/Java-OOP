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
        }
    }

    public int getStok() {
        return stok;
    }

    public void tambahStok(int jumlah) {
        if (jumlah > 0) {
            stok += jumlah;
        }
    }

    public void tampilkanInfo() {
        System.out.println("Nama Produk : " + namaProduk);
        System.out.printf("Harga       : Rp %,.0f%n", harga);
        System.out.println("Stok        : " + stok + " unit");
    }
}
