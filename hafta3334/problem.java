package hafta3334;

public class problem {
    public static void main(String[] args) {
        // Problem: Verilen bir sayının basamakları toplamını nasıl buluruz? Örn: 153 -> 1+5+3 = 9.
        
        // 1. Bir toplam değişkeni oluştur ve 0'a eşitle
        // 2. Sayı 0'dan büyük olduğu sürece bir while döngüsü kur(while(sayi > 0))
        // 3. Döngü içinde sayının son basamağını %10 ile al (int basamak = sayi % 10;)
        // 4. Bu basamağı toplam'a ekle
        // 5. Saytının son basamağını / 10 ile at (sayi = sayi / 10)

        int sayi = 15345874;
        int orijinalSayi = sayi; // Orijinasl sayıyı kaybetmemek için kopyasını aldım.
        int toplam = 0;

        while (sayi > 0) {
            int basamak = sayi % 10; // Son basamağı aldım (153 -> 3)
            toplam += basamak; // basamağı toplama ekledim
            sayi /= 10; // Son basamağı atıyorum (153 -> 15)

        }

        System.out.println(orijinalSayi + " Sayısının basamaklar toplamı: " + toplam);
    }   
}
