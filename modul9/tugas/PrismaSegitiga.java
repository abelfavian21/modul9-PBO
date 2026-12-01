public class PrismaSegitiga extends BangunRuang {
    double alasSegitiga;
    double tinggiSegitiga;
    double sisiA;
    double sisiB;
    double tinggiPrisma;

    public PrismaSegitiga(double alasSegitiga, double tinggiSegitiga, double sisiA, double sisiB, double tinggiPrisma) {
        this.alasSegitiga = alasSegitiga;
        this.tinggiSegitiga = tinggiSegitiga;
        this.sisiA = sisiA;
        this.sisiB = sisiB;
        this.tinggiPrisma = tinggiPrisma;
    }

    public double volume() {
        return 0.5 * alasSegitiga * tinggiSegitiga * tinggiPrisma;
    }

    public double luasPermukaan() {
        double luasAlas = 0.5 * alasSegitiga * tinggiSegitiga;
        double kelilingAlas = alasSegitiga + sisiA + sisiB;
        return 2 * luasAlas + kelilingAlas * tinggiPrisma;
    }
}
