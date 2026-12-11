public class EnkapsulasiDasar {
    private String nama;
    private String nim;

    public String getNama() {
        return this.nama;
    }

    public void setNama(String nama) {
        if (nama != null && !nama.isBlank()) {
            this.nama = nama;
        }
    }

    public String getNim() {
        return this.nim;
    }

    public void setNim(String nim) {
        if (nim != null && !nim.isBlank()) {
            this.nim = nim;
        }
    }

    public static void main(String[] args) {
        EnkapsulasiDasar objek = new EnkapsulasiDasar();
        objek.setNama("John Smith");
        objek.setNim("20240801001");

        System.out.println("Nama : " + objek.getNama());
        System.out.println("NIM  : " + objek.getNim());
    }
}
