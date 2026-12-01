public class JajarGenjang extends methodAbstract {
    int alas = 10;
    int tinggi = 6;
    int sisiMiring = 7;

    public int luas() {
        return alas * tinggi;
    }

    public int keliling() {
        return 2 * (alas + sisiMiring);
    }
}
