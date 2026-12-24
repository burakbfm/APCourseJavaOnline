package hafta2930;

public class gorev5 {
    public static void main(String[] args) {
        // Bir sayının faktöriyelini hesaplayan bir program yazmalarını isteyin (Örn: 5! = 5 * 4 * 3 * 2 * 1). Bu,
        // toplama yerine çarpma kullanılan bir biriktirici (aggregator) kalıbıdır.Toplam değişkenini 0’dan
        // başlattığımız gibi, çarpım değişkenini etkisiz eleman olan 1’den başlamalaı
        int sayac = 1;
        int toplam = 1;
        while (sayac <= 5) {
            System.out.println(sayac);
            toplam *= sayac; // toplam = toplam * sayac
            sayac++;
        }

        System.out.println("1 - 5 Arası sayıların çarpımı (5!): " + toplam);
    }
}
