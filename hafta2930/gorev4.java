package hafta2930;

public class gorev4 {
    public static void main(String[] args) {
        // Senaryo 2: Toplam Hesaplama (Biriktirici Modeli) 1 - 10 a kadar olan sayıların toplamı.
        int sayac = 1;
        int toplam = 0;
        while (sayac <= 10) {
            System.out.println(sayac);
            toplam += sayac; // toplam = toplam + sayac
            sayac++;
        }

        System.out.println("1 - 10 Arası sayıların toplamı: " + toplam);
    }
}
