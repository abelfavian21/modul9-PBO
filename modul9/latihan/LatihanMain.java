public class LatihanMain {
    public static void main(String[] args) {
        methodAbstract persegiPanjang = new PersegiPanjang();
        methodAbstract jajarGenjang = new JajarGenjang();
        methodAbstract lingkaran = new Lingkaran();
        methodAbstract segitiga = new Segitiga();
        methodAbstract layang = new Layang();

        System.out.println("Layang Layang");
        System.out.println("Luas = " + layang.getLuas());
        System.out.println("Keliling = " + layang.getKell());
        System.out.println();

        System.out.println("Persegi Panjang");
        System.out.println("Luas = " + persegiPanjang.getLuas());
        System.out.println("Keliling = " + persegiPanjang.getKell());
        System.out.println();

        System.out.println("Jajar Genjang");
        System.out.println("Luas = " + jajarGenjang.getLuas());
        System.out.println("Keliling = " + jajarGenjang.getKell());
        System.out.println();

        System.out.println("Lingkaran");
        System.out.println("Luas = " + lingkaran.getLuas());
        System.out.println("Keliling = " + lingkaran.getKell());
        System.out.println();

        System.out.println("Segitiga");
        System.out.println("Luas = " + segitiga.getLuas());
        System.out.println("Keliling = " + segitiga.getKell());
        System.out.println();
    }
}