public class Kerucut extends BangunRuang {
    double jariJari;
    double tinggi;

    public Kerucut(double jariJari, double tinggi) {
        this.jariJari = jariJari;
        this.tinggi = tinggi;
    }

    public double garisPelukis() {
        return Math.sqrt(jariJari * jariJari + tinggi * tinggi);
    }

    public double volume() {
        return Math.PI * jariJari * jariJari * tinggi / 3;
    }

    public double luasPermukaan() {
        return Math.PI * jariJari * (jariJari + garisPelukis());
    }
}
