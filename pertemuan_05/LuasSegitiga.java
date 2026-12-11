public class LuasSegitiga {
    private double alas;
    private double tinggi;
    private double luas;

    public void setAlas(double alas) {
        this.alas = alas > 0 ? alas : 0;
    }

    public void setTinggi(double tinggi) {
        this.tinggi = tinggi > 0 ? tinggi : 0;
    }

    public double getAlas() {
        return this.alas;
    }

    public double getTinggi() {
        return this.tinggi;
    }

    public double getLuas() {
        this.luas = 0.5 * this.alas * this.tinggi;
        return this.luas;
    }
}
