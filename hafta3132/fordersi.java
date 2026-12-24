package hafta3132;

public class fordersi {
    public static void main(String[] args) {
        // while () {} | TEKRAR SAYISINI BİLMEDİĞİM DURUMLAR İÇİN KULLANIRIM
        // for () {} | TEKRAR SAYISININ BAŞTAN BELLİ OLDUĞU DURUMLARDA KULLANILIR.

        /* 
        sayac = 0;              - BAŞLATMA
        while (sayac < 5) {     - KOŞUL
            sayac++;            - GÜNCELLEME
        }
        
        for (başlatma; koşul; güncelleme) {
            - 1 BAŞLATMA: Döngü başlamadan sadece bir kez çalışır. Genellikle döngü sayacı burada oluşturulur | int i = 0;
            - 2 KOŞUL: Her döngü adımının başında kontrol edilir. true ise döngü devam eder false ise döngü biter
            - 3 GÜNCELLEME: Her döngü adımının sonunda çalıştırılır. Genellikle sayaç burada artırılır. | i++
        }   
        */

        for (int i = 1; i <= 10; i++) {
            System.out.println("FOR Sayı: " + i);
        }

        int sayac = 1;
        while (sayac <= 10) {
            System.out.println("WHILE Sayı: " + sayac);
            sayac++;
        }
    }
}
