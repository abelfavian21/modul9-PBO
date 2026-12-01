public class Layang extends methodAbstract{
    int diagonal1 = 10;
    int diagonal2 = 8;
    int sisipendek = 4;
    int sisipanjang = 7;

    public int luas() {
        return diagonal1 * diagonal2 / 2;
    }

    public int keliling() {
        return 2 * (sisipendek + sisipanjang);
    }

    
}
