package hafta3334;

public class gorev2 {
    public static void main(String[] args) {
        // 1’den 100’e kadar olan sayılardan 7’ye tam
        // bölünenleri ekrana yazdıran basit bir for döngüsü pratiği verin.

        for (int i = 1; i <=100; i++) {
            if (i % 7 == 0) {
                System.out.println(i + " Sayısı 7 ye "+ i/7 + " kere bölünebiliyor.");
            }
        }
    }
}
