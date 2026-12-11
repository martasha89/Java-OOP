public class Elektronik extends Produk {
    private int garansiBulan;

    public Elektronik(String namaProduk, double harga, int stok, int garansiBulan) {
        super(namaProduk, harga, stok);
        setGaransiBulan(garansiBulan);
    }

    public int getGaransiBulan() {
        return garansiBulan;
    }

    public void setGaransiBulan(int garansiBulan) {
        if (garansiBulan >= 0) {
            this.garansiBulan = garansiBulan;
        }
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Garansi     : " + garansiBulan + " bulan");
    }
}
