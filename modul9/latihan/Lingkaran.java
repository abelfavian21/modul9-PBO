public class Lingkaran extends methodAbstract {
    int jariJari = 7;

    public int luas() {
        return (int) Math.round(Math.PI * jariJari * jariJari); //mathround = membulatkan bilangan ke bilangan terdekat
    }

    public int keliling() {
        return (int) Math.round(2 * Math.PI * jariJari);
    }
}
