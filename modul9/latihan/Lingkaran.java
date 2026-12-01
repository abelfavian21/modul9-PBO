public class Lingkaran extends methodAbstract {
    int jariJari = 7;

    public int luas() {
        return (int) Math.round(Math.PI * jariJari * jariJari);
    }

    public int keliling() {
        return (int) Math.round(2 * Math.PI * jariJari);
    }
}
