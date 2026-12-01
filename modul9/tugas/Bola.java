public class Bola extends BangunRuang {
    double jariJari;

    public Bola(double jariJari) {
        this.jariJari = jariJari;
    }

    public double volume() {
        return 4.0 / 3.0 * Math.PI * jariJari * jariJari * jariJari;
    }

    public double luasPermukaan() {
        return 4 * Math.PI * jariJari * jariJari;
    }
}
