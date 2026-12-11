public class LuasLingkaran {
    private double jejari;
    private double luas;

    public void setJejari(double jejari) {
        this.jejari = jejari > 0 ? jejari : 0;
    }

    public double getJejari() {
        return this.jejari;
    }

    public double getLuas() {
        this.luas = Math.PI * Math.pow(this.jejari, 2);
        return this.luas;
    }
}
