public class SingleInheritanceDemo {
    static class One {
        public void printPbo() {
            System.out.println("Pemrograman Berorientasi Objek");
        }
    }

    static class Two extends One {
        public void printJava() {
            System.out.println("dengan JAVA");
        }
    }

    public static void main(String[] args) {
        Two obj = new Two();
        obj.printPbo();
        obj.printJava();
        obj.printPbo();
    }
}
