public class Main {
    public static void main(String[] args) {
        // Hitung luas segitiga
        LuasSegitiga segitiga = new LuasSegitiga();
        segitiga.setAlas(2);
        segitiga.setTinggi(3);
        double luasSegitiga = segitiga.getLuas();

        // Hitung luas persegi panjang
        PersegiPanjang persegiPanjang = new PersegiPanjang();
        persegiPanjang.setPanjang(4);
        persegiPanjang.setLebar(2);
        double luasPersegiPanjang = persegiPanjang.getLuas();

        // Hitung luas setengah lingkaran
        LuasLingkaran lingkaran = new LuasLingkaran();
        lingkaran.setJejari(2);
        double luasSetengahLingkaran = 0.5 * lingkaran.getLuas();

        // Hitung luas daerah yang diarsir
        double luasArsir = luasSegitiga + luasPersegiPanjang - luasSetengahLingkaran;

        System.out.printf("Luas segitiga           : %.2f cm2%n", luasSegitiga);
        System.out.printf("Luas persegi panjang    : %.2f cm2%n", luasPersegiPanjang);
        System.out.printf("Luas setengah lingkaran : %.4f cm2%n", luasSetengahLingkaran);
        System.out.println("Luas daerah diarsir     : " + luasArsir + " cm2");
    }
}
