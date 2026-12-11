public class Banana extends Fruits {
    private double lengthCm;

    public Banana(String name, String color, double lengthCm) {
        super(name, color);
        this.lengthCm = lengthCm;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("--- Informasi Pisang ---");
        super.tampilkanInfo();
        System.out.printf("Panjang   : %.1f cm%n", lengthCm);
    }
}
