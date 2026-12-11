public class MultilevelInheritanceDemo {
    static class Satu {
        public void printPbo() {
            System.out.println("Pemrograman Berorientasi Objek");
        }
    }

    static class Dua extends Satu {
        public void printJava() {
            System.out.println("dengan JAVA");
        }
    }

    static class Tiga extends Dua {
        public void printPenutup() {
            System.out.println("Multilevel Inheritance Berhasil");
        }
    }

    public static void main(String[] args) {
        Tiga obj = new Tiga();
        obj.printPbo();
        obj.printJava();
        obj.printPenutup();
    }
}
