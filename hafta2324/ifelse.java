package hafta2324;

public class ifelse {
    public static void main(String[] args) {
        /* 
        if (KOŞUL) {
            KOŞUL DOĞRUYSA ÇALIŞACAK KODLAR
        } else {
            ELSE KOŞUL YAZMIYORUM ÇÜNKÜ İFİN İÇİNE YAZILAN KOŞUL DOĞRU OLMADIĞI ANLARDA ELSE KISMI ÇALIŞACAK
        }
        */
        // TEK Mİ ÇİFT Mİ (BİR SAYININ TEK Mİ ÇİFT Mİ OLDUĞUNU ÖĞRENMEK)

        int sayi = 5416;

        System.out.println("Kontrol Edilen Sayı: " + sayi);
        // Bir sayının 2'ye bölümünden kalan 0 ise o sayı çifttir

        if (sayi % 2 == 0) {
            System.out.println("Bu Sayı ÇİFTTİR.");
        } else {
            System.out.println("Bu Sayı TEKTİR.");
        }

    }
    
}
