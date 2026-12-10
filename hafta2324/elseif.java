package hafta2324;

public class elseif {
    public static void main(String[] args) {
        // İkiden fazla olası duruma sahip problemler için if else şeklinde bir zincir(multi-way selection).

        // if (KOŞUL) {
        //     KOŞUL DOĞRUYSA ÇALIŞACAK KISIM
        // } else if (KOŞUL2) {
        //     KOŞUL2 DOĞRUYSA ÇALIŞACAK KISIM
        // } else if (KOŞUL3) {
        //     KOŞUL 3 DOĞRUYSA ÇALIŞACAK KISM
        // } else {
        //     HİÇBİR KOŞUL DOĞRU DEĞİLSE
        // }

        // en zor ihtimalden en kolay ihtimalle gitmlesiniz sıralama çok önemlidir. Çünkü koşullar yukarıdan aşşağı taranır.
        // koşul sağlandığı an aşşağıda kalan koşullara bakılmaz.
        int yas = 16;
        int para = 10;
        int ehliyet_ucret = 3500;
        int ehliyet_yas = 18;
        // || veya * && ve | veya iki ihtimalden birinin olması yeterldiri * ve de ise iki ihtimalde doğruı olmalidir
        if (yas >= ehliyet_yas && para >= ehliyet_ucret) {
            System.out.println("Yaşınız ve Paranız ehliyet almaya uygun. Ehliyet Sonrası Cepte kalacak para: " + (para -ehliyet_ucret));
        } else if (yas >= ehliyet_yas && ehliyet_ucret > para) {
            System.out.println("Yaşınız yetiyor fakat ehliyet ücreti yetersiz eksik miktar: " + (ehliyet_ucret - para));
        } else if (ehliyet_yas > yas && para >= ehliyet_ucret) {
            System.out.println("Paranız yetiyor ama yaşınız yetmiyor. Ehliyet için beklemeniz gereken sene: " + (ehliyet_yas - yas));
        } else if (ehliyet_yas > yas && ehliyet_ucret > para) {
            System.out.println("HEM PARANIZ HEMDE YAŞINIZ YETMİYOR. BEKLEMENİZ GEREKEN SENE: " + (ehliyet_yas - yas) + " İHTİYACINIZ OLAN PARA: " + (ehliyet_ucret - para));
        } else {
            System.out.println("GİRİLEN VERİLER YANLIŞTIR.");
        }

    }
}
