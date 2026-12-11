public class Mahasiswa {
    private String nama;
    private String nim;
    private String jurusan;

    public Mahasiswa(String nama, String nim, String jurusan) {
        setNama(nama);
        setNim(nim);
        setJurusan(jurusan);
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        if (nama != null && !nama.isBlank()) {
            this.nama = nama.trim();
        }
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        if (nim != null && !nim.isBlank()) {
            this.nim = nim.trim();
        }
    }

    public String getJurusan() {
        return jurusan;
    }

    public void setJurusan(String jurusan) {
        if (jurusan != null && !jurusan.isBlank()) {
            this.jurusan = jurusan.trim();
        }
    }

    public void tampilkanProfil() {
        System.out.println("Nama    : " + nama);
        System.out.println("NIM     : " + nim);
        System.out.println("Jurusan : " + jurusan);
    }
}
