public class FruitsDemo {
    public static void main(String[] args) {
        Apple apel = new Apple("Apel Malang", "Hijau Kemerahan", "Manis sedikit asam");
        Banana pisang = new Banana("Pisang Cavendish", "Kuning Cerah", 18.5);

        apel.tampilkanInfo();
        apel.tumbuh();

        System.out.println();

        pisang.tampilkanInfo();
        pisang.tumbuh();
    }
}
