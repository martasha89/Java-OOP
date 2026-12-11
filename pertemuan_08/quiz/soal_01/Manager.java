public class Manager extends Employee {
    private double allowance;
    private String divisi;

    public Manager(String name, double salary, double allowance, String divisi) {
        super(name, salary);
        this.allowance = allowance;
        this.divisi = divisi;
    }

    @Override
    public double hitungTotalPenghasilan() {
        return salary + allowance;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("--- Data Manager ---");
        super.tampilkanInfo();
        System.out.println("Divisi      : " + divisi);
        System.out.printf("Tunjangan   : Rp %,.0f%n", allowance);
        System.out.printf("Total Gaji  : Rp %,.0f%n", hitungTotalPenghasilan());
    }
}
