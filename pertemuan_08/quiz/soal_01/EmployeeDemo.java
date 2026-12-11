public class EmployeeDemo {
    public static void main(String[] args) {
        Lecturer dosen = new Lecturer("Dr. Andi Pratama", 7_500_000, 2_000_000, "Pemrograman Berorientasi Objek");
        Manager manajer = new Manager("Rina Kusuma", 10_000_000, 3_500_000, "Teknologi Informasi");

        dosen.tampilkanInfo();
        System.out.println();
        manajer.tampilkanInfo();
    }
}
