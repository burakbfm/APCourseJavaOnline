package hafta2122;

public class NotKontrol {
    public static void main(String[] args) {
        // boolen ve Karşılaştırma Operatörleri

        // true / false
        // == Eşit mi? (matematiksel ifadeler için String ifade için .equals())
        // != Eşit değil mi
        // > Büyük mü
        // < Küçük mü
        // >= Büyük eşit mi
        // <= Küçük eşit mi

        // EN BASİT KARAR YAPISI. EĞER PARANTEZ İÇERİSİNDEKİ KOŞUL true ise, süslü parantezlerin içindeki kodu çalıştır. false ise bloğuı atla
        // if (KOŞUL) {KOŞUL DOĞRUYSA ÇALIŞACAK KOD}

        // NİR ÖĞRENCİNİN NOTUNA GÖRE SINIFI GEÇİP GEÇEMDİĞİNE BAKALIM.

        int ogrenciNotu = 75;
        int gecmeNotu = 50;

        System.out.println("Öğrencinin Notu: " + ogrenciNotu);
        
        if (ogrenciNotu >= gecmeNotu) {
            System.out.println("Tebrikler Dersi geçtiniz!");
        }

        System.out.println("Program bitti");

    }
}
