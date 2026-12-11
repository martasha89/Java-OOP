public class PersonDemo {
    public static void main(String[] args) {
        Student mahasiswa = new Student("Budi Santoso", 20, "20240801001", "Teknik Informatika");
        Teacher pengajar = new Teacher("Ibu Sari Wijaya", 36, "Pemrograman Berorientasi Objek", 8_000_000);

        mahasiswa.tampilkanInfo();
        mahasiswa.perkenalan();
        mahasiswa.belajar();

        System.out.println();

        pengajar.tampilkanInfo();
        pengajar.perkenalan();
        pengajar.mengajar();
    }
}
