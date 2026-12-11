public class Teacher extends Person {
    private String subject;
    private double salary;

    public Teacher(String name, int age, String subject, double salary) {
        super(name, age);
        this.subject = subject;
        this.salary = salary;
    }

    public void mengajar() {
        System.out.println(name + " sedang mengajar mata kuliah " + subject + ".");
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("--- Data Pengajar (Teacher) ---");
        super.tampilkanInfo();
        System.out.println("Bidang  : " + subject);
        System.out.printf("Gaji    : Rp %,.0f%n", salary);
    }
}
