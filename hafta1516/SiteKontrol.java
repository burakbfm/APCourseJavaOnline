package hafta1516;

public class SiteKontrol {
    public static void main(String[] args){
        String cumle = "Merhabalar, benim adım Burak Üstün.";
        
        // .length(): String'in karakter uzunluğunu bir int olarak döndürür
        System.out.println("Cumle değişkeninin karakter uzunluğu: " + cumle.length());

        // .indexOf(String aranan): aranan metnin, String içinde ilk geçtiği yerin başlangıç indeksini int olarak döndürr.
        // Eğer metni bulamazsa -1 olarak döndürür. indexler 0'dan atanmaya başlar.
        System.out.println("Burak kelimesinin ilk geçtiği yerin konumu: " + cumle.indexOf("Burak"));

        // .substring(): String'in bir parçasını kopyalayıp yeni bir String olarak döndürür.
        // İki versiyonu:
        // I : .substring(int baslangic): Verilen indeksten başlayarak String'in sonuna kadar olan kısmı alır.
        // II: .substring(int baslangic, int bitis) baslangıç indeksinden başlar, bitis indeksine kadar olan kısmı alır.
        // ANCAK: bitis İNDEKSİ DAHİL DEĞİLDİR!. Bu kural çok önemlidir.

        System.out.println("Burak ve sonrası: " + cumle.substring(23));
        System.out.println("Sadece Burak kısmı : " + cumle.substring(23,28));

        
    }
    
}
