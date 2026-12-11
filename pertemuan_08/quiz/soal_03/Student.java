public class Student extends Person {
    private String studentId;
    private String major;

    public Student(String name, int age, String studentId, String major) {
        super(name, age);
        this.studentId = studentId;
        this.major = major;
    }

    public void belajar() {
        System.out.println(name + " sedang mempelajari materi jurusan " + major + ".");
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("--- Data Mahasiswa (Student) ---");
        super.tampilkanInfo();
        System.out.println("NIM     : " + studentId);
        System.out.println("Jurusan : " + major);
    }
}
