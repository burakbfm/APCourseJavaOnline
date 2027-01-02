
public class problem1 {

    public static void main(String[] args) {
        // Size sırayla 5 tane  söylicem 17, 4, 25,11,22
        int sayi = 28491;
        int orijinalSayi = sayi;
        int enBuyuk = -1;

        while (sayi > 0) {
            int basamak = sayi % 10;
            if (basamak > enBuyuk) {
                enBuyuk = basamak;
            }
            sayi = sayi / 10;
        }

        System.out.println(orijinalSayi + " Sayısının en büyük basamağı " + enBuyuk);
    }
}
