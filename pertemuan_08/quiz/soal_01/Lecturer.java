public class Lecturer extends Employee {
    private double benefit;
    private String mataKuliah;

    public Lecturer(String name, double salary, double benefit, String mataKuliah) {
        super(name, salary);
        this.benefit = benefit;
        this.mataKuliah = mataKuliah;
    }

    @Override
    public double hitungTotalPenghasilan() {
        return salary + benefit;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("--- Data Dosen (Lecturer) ---");
        super.tampilkanInfo();
        System.out.println("Mata Kuliah : " + mataKuliah);
        System.out.printf("Tunjangan   : Rp %,.0f%n", benefit);
        System.out.printf("Total Gaji  : Rp %,.0f%n", hitungTotalPenghasilan());
    }
}
