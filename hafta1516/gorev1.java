package hafta1516;

public class gorev1 {
    public static void main(String[] args) {
        // Basit bir kullanıcı adı ve şifre kontrol programı yazmalarını isteyin. Programda String
        // dogruKullanici = "kodrix"; ve String dogruSifre = "12345"; olsun. Kullanıcının girdiğini temsil
        // eden (şimdilikkod içinde sabit olaraktanımlanacak) String girilenKullanici ve String
        // girilenSifre değişkenlerini .equals() ile kontrol edin

        String kullaniciAdi = "Kodrix";
        String sifre = "123456";

        String girilenKullaniciAdi = "Kodrix";
        String girilenSifre = "12345";

        System.out.println("Kullanıcı Adı Girişi: " + (kullaniciAdi.equals(girilenKullaniciAdi)));
        System.out.println("Şifre Girişi: " + (sifre.equals(girilenSifre)));

    }
    
}
