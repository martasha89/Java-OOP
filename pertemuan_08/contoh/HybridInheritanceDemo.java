public class HybridInheritanceDemo {
    static class TataSurya {
    }

    static class Bumi extends TataSurya {
    }

    static class Mars extends TataSurya {
    }

    static class Bulan extends Bumi {
    }

    public static void main(String[] args) {
        TataSurya tataSurya = new TataSurya();
        Bumi bumi = new Bumi();
        Mars mars = new Mars();
        Bulan bulan = new Bulan();

        System.out.println("tataSurya instanceof TataSurya : " + (tataSurya instanceof TataSurya));
        System.out.println("bumi instanceof Bumi           : " + (bumi instanceof Bumi));
        System.out.println("mars instanceof TataSurya      : " + (mars instanceof TataSurya));
        System.out.println("bulan instanceof Bumi          : " + (bulan instanceof Bumi));
        System.out.println("bulan instanceof TataSurya     : " + (bulan instanceof TataSurya));
    }
}
