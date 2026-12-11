public class Fruits {
    protected String name;
    protected String color;

    public Fruits(String name, String color) {
        this.name = name;
        this.color = color;
    }

    public void tumbuh() {
        System.out.println(name + " tumbuh subur di kebun buah.");
    }

    public void tampilkanInfo() {
        System.out.println("Nama Buah : " + name);
        System.out.println("Warna     : " + color);
    }
}
