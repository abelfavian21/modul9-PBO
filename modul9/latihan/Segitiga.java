public class Segitiga extends methodAbstract {
    int alas = 6;
    int tinggi = 4;
    int sisiA = 5;
    int sisiB = 5;

    public int luas() {
        return alas * tinggi / 2;
    }

    public int keliling() {
        return alas + sisiA + sisiB;
    }
}
