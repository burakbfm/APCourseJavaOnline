package hafta3334;

public class gorev1 {
    public static void main(String[] args) {
        // Az önce öğrendiğiniz basamak ayrıştırma mantığını bir for döngüsü içine
        // yerleştirerek 100 ile 999 arasındaki tüm sayıların basamakları toplamını ekrana yazdıran bir
        // program yazın.

        // ÇÖZÜM 1 ÇINAR
        // for (int i = 100; i <=9999; i++) {
        //     int birler = i % 10;
        //     int onlar = (i / 10) % 10;
        //     int yuzler = i /100;
            
        //     int toplam = birler + onlar + yuzler;
        //     System.out.println(i +" Sayısının basamaklar toplamı " +  toplam);
        // }

        // ÇÖZÜM 2 ELA - ATA
        for (int i = 100; i <= 9999; i++) {
            int toplam = 0;
            int sayi = i;

            while (sayi > 0) {
                int basamak = sayi % 10; // Son basamağı aldım (153 -> 3)
                toplam += basamak; // basamağı toplama ekledim
                sayi /= 10; // Son basamağı atıyorum (153 -> 15)-

            }
            System.out.println(i + " Basamak Toplamı: " + toplam);
        }
    }
}
