public class ContohAccessModifier {
    static class ItemKatalog {
        private String namaItem;
        protected double harga;
        public String kategori;

        public ItemKatalog(String namaItem, double harga, String kategori) {
            this.namaItem = namaItem;
            this.harga = Math.max(0, harga);
            this.kategori = kategori;
        }

        public String getNamaItem() {
            return namaItem;
        }

        public double getHarga() {
            return harga;
        }
    }

    static class ItemElektronik extends ItemKatalog {
        private String garansi;

        public ItemElektronik(String namaItem, double harga, String garansi) {
            super(namaItem, harga, "Elektronik");
            this.garansi = garansi;
        }

        public void tampilkanDetail() {
            // namaItem diakses melalui getter karena bersifat private di superclass
            System.out.println("Nama Item : " + getNamaItem());
            // harga dapat diakses langsung di subclass karena bersifat protected
            System.out.printf("Harga     : Rp %,.0f%n", harga);
            // kategori bersifat public
            System.out.println("Kategori  : " + kategori);
            System.out.println("Garansi   : " + garansi);
        }
    }

    public static void main(String[] args) {
        ItemElektronik monitor = new ItemElektronik("Monitor LED 24 inci", 2_150_000, "2 Tahun");
        System.out.println("=== Contoh Access Modifier & Inheritance ===");
        monitor.tampilkanDetail();
    }
}
