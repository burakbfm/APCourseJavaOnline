package hafta2930;

public class dongu {
    public static void main(String[] args) {
        // while
        // if (KOŞUL) {KOŞUL DOĞRUYSA ÇALIŞACAK KOD} KOŞUL DOĞRUYSA BİR KERE ÇALIŞIR
        // while (KOŞUL) {KOŞUL DOĞRUYSA ÇALIŞACAK KOD} KOŞUL DOĞRU OLDUĞU SÜRECE ÇALIŞIR (SONSUZA KADAR ÇALIŞABİLİRT)

        int sayac = 0;
        while (10 > sayac) { // HER KOD ÇALIŞTIĞINDA KOŞUL TEKRAR İNCELENİR. VE KOŞUL DOĞRU OLDUĞU SÜRECE İÇERİDEKİ KOD ÇALIŞIR
            System.out.println(sayac +" Burak Üstün");
            sayac++;
        }

        System.out.println("Naber");

        // 1 BAŞLATMA (Initiallization): Döngüyü kontrol edecek değişkenin döngüden önce bir başlanguç değerien sahip olması gerekir. (int sayac = 0)

        // 2 KOŞUL (Condition): Döngünün her adımda devam edip etmeyeceğini kontrol eden boolean ifadedir (While (10 > sayac))

        // 3 GÜNCELLEME (Update): Döngü kontrol değişkeninin, koşulu bir noktada false yapacak şekilde döngünün içinde değiştirimesidir (sayac++)
    }
    
}
