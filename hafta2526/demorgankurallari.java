package hafta2526;

public class demorgankurallari {
    public static void main(String [] args) {
        // KISA DEVRE DEĞERLENDİRMESİ (SHORT CİRCUİT EVALUATİON)

        // && (VE): Eğer ilk koşul false ise, sonucunun ne olursa olsun false olacağı bellidir.
        // Bu yüzden Java, ifadenin ikinsi kısmını kontrol etmeden atlar. Bu, özellikle null kontrollerinde kataları önler.
        // if (kullanici != null && kullanici.isAdmin()) {}

        // || (VEYA): Eğer ilk koşul true ise, sonucunun ne olursa olsun true olacağı bellidir.
        // Bu yüzden java ikinci kısmı kontrol etmeden atlar.

        // De Morhan Kuralları ile Mantığı Tersine Çevirme

        // Kural 1: !(A && B) = !A || !B
        // "Hem 18 yaşından büyük Hem de ehliyeti var" DEĞİLSE demek "Ya 18 yaşından büyük değil veya ehliyeti yok"

        // Kural 2: !(A || B) = !A && !B
        // "Günlerden Cumartesi Veya PaZAR" DEĞİLSE demek "Günlerden Cumartesi değil VE Pazar değil" demektir.

        String kullaniciAdi = null;
        if (kullaniciAdi != null && kullaniciAdi.equals("admin")) {
            System.out.println("Admin girişi yapıldı");
        } else {
            System.out.println("Güvenli kontrol:Admin giriş ypamadı veya kullanici yok");
        }
    }
}
