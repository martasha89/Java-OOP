public class Person {
    protected String name;
    protected int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void perkenalan() {
        System.out.println("Halo, saya " + name + " berusia " + age + " tahun.");
    }

    public void tampilkanInfo() {
        System.out.println("Nama : " + name);
        System.out.println("Umur : " + age + " tahun");
    }
}
