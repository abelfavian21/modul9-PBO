public class TugasMain {
    public static void main(String[] args) {
        BangunRuang balok = new Balok(6, 4, 3);
        BangunRuang kubus = new Kubus(5);
        BangunRuang bola = new Bola(7);
        BangunRuang kerucut = new Kerucut(3, 4);
        BangunRuang prisma = new PrismaSegitiga(6, 4, 5, 5, 10);

        System.out.println("Balok");
        System.out.printf("Volume = %.2f%n", balok.getVolume());
        System.out.printf("Luas Permukaan = %.2f%n", balok.getLuasPermukaan());
        System.out.println();

        System.out.println("Kubus");
        System.out.printf("Volume = %.2f%n", kubus.getVolume());
        System.out.printf("Luas Permukaan = %.2f%n", kubus.getLuasPermukaan());
        System.out.println();

        System.out.println("Bola");
        System.out.printf("Volume = %.2f%n", bola.getVolume());
        System.out.printf("Luas Permukaan = %.2f%n", bola.getLuasPermukaan());
        System.out.println();

        System.out.println("Kerucut");
        System.out.printf("Volume = %.2f%n", kerucut.getVolume());
        System.out.printf("Luas Permukaan = %.2f%n", kerucut.getLuasPermukaan());
        System.out.println();

        System.out.println("Prisma Segitiga");
        System.out.printf("Volume = %.2f%n", prisma.getVolume());
        System.out.printf("Luas Permukaan = %.2f%n", prisma.getLuasPermukaan());
        System.out.println();
    }
}