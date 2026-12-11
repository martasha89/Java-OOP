public class Employee {
    protected String name;
    protected double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public double hitungTotalPenghasilan() {
        return salary;
    }

    public void tampilkanInfo() {
        System.out.println("Nama        : " + name);
        System.out.printf("Gaji Pokok  : Rp %,.0f%n", salary);
    }
}
