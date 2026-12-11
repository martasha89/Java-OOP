public class Apple extends Fruits {
    private String taste;

    public Apple(String name, String color, String taste) {
        super(name, color);
        this.taste = taste;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("--- Informasi Apel ---");
        super.tampilkanInfo();
        System.out.println("Rasa      : " + taste);
    }
}
