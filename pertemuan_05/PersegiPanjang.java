public class PersegiPanjang {
    private double panjang;
    private double lebar;
    private double luas;

    public void setPanjang(double panjang) {
        this.panjang = panjang > 0 ? panjang : 0;
    }

    public void setLebar(double lebar) {
        this.lebar = lebar > 0 ? lebar : 0;
    }

    public double getPanjang() {
        return this.panjang;
    }

    public double getLebar() {
        return this.lebar;
    }

    public double getLuas() {
        this.luas = this.panjang * this.lebar;
        return this.luas;
    }
}
