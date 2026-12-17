package hafta2728;

public class kargohesaplama {
    public static void main(String[] args) {
        // Senaryo: Bir e-ticaret sitesi 500 TL üzeri alışverişlerde kargoyu bedava yapıyor. 500 TL altındaki
        // alışverişlerde ise kargo ücreti 30 TL. Ancak,eğer kullanıcı “VIP üye” ise, 500 TL altındaki
        // alışverişlerde kargo ücreti 15 TL oluyor.

        double sepetTutari = 320.0;
        boolean vipUyeMi = false;
        double kargoUcreti;

        if (sepetTutari >= 500) {
            kargoUcreti = 0.0;
            System.out.println("500 TL ve üzeri alışverişiniz için kargo ücretsiz!");
        } else {
            System.out.println("Sepet tutarınız 500 TL'nin altında.");
            if (vipUyeMi == true) {
                kargoUcreti = 15.0;
                System.out.println("VIP üye olduğunuz için indirimli kargo: 15.0 TL");
            } else {
                kargoUcreti = 30.0;
                System.out.println("Standart kargo ücreti: 30.0 TL");
            }
        }
        double toplamOdeme = sepetTutari + kargoUcreti;
        System.out.println("Toplam Ödenecek Tutar: " + toplamOdeme + " TL");

    }
}
