package hafta1516;

public class StringKarsilastirma {
    public static void main(String[] args) {
        // String - Metinsel = "Burak"  | integer - Sayısal = 5 | double - kesirli = 6.2 | boolen - TF = True / Falsew
        String kelime1 = "Burak";
        String kelime2 = "Burak";

        String kelime3 = new String("Burak");
        String kelime4 = new String("Burak");

        System.out.println(kelime1 == kelime2); // Normal - Normal = True
        System.out.println(kelime1 == kelime3); // Normal - New = False
        System.out.println(kelime3 == kelime4); // New - New = False

        // == Operatörü, ilkel tipler (int, double) için değerleri karşışaştırırken,
        // nesnelker için hafızadaki adreslerini(referanslarını) karşılaştırır.

        // Elinizde iki farklı evin anahtarı (rreferanslar) var. İki evv de (nesneler) birebir aynı tasarıma sahip olabilir. .equals() metodu,
        // evlerin içine girip "iki ev de aynı ?" diye kontrol eder. == operatörü ise sadece "Elimdeki iki anahtar aynı mı?" diye kontrol eder.
        // Yukarıdaki örnekte, iki farklı new ile hafızada iki ayrı nesne oluşturduk, bu yüzden anahtarlar(referanslar) farklıdır.
        
        // NESNELERİN İÇERİĞİNİ KARŞILAŞTIRIRKEN HER ZAMAN .equals() metodu kullanılır. STRİNG KIYASTA HER ZAMAN .equals
        System.out.println(kelime1.equals(kelime2)); // Normal - Normal = True
        System.out.println(kelime1.equals(kelime3)); // Normal - New = True
        System.out.println(kelime3.equals(kelime4)); // New - New = True

        // .equals sadece eşit olup olmadıklarını söyler. Peki hangisinin sözlükte önce geldiğini nasıl anlarız.


        
        // kelime1.compareTo(kelime2) bu metot int döndürür.
        // Sıfır(0): Eğer kelime1 ve kelim2 eşitse.
        // Negatif Sayı: Eğer kelime1 alfabetik olarak kelime2'den önce geliyorsa | "armut".compareTo("elma")
        // Pozitif Sayı: Eper kelime1 alfabetik olarak kelime2'den sonra geliyorsa | "zebra".compareTo("kedi")



    }
    
}
