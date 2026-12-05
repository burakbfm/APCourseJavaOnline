package hafta1718;

public class alisverissepeti {
    public static void main(String[] args) {
        // 1. Ürün Bilgileri
        String urun1_adi = "Süt";
        double urun1_fiyat = 30.0;
        int urun1_adet = 2;
        // 2. Ürün Bilgileri
        String urun2_adi = "Ekmek";
        double urun2_fiyat = 10.0;
        int urun2_adet = 1;
        // Sabit Değerler
        double kdvOrani = 0.18; // %18 KDV

        // 2. aşama
        double urun1_toplam = urun1_fiyat * urun1_adet;
        double urun2_toplam = urun2_fiyat * urun2_adet;

        double aratoplam = urun1_toplam + urun2_toplam;
        double toplamkdv = aratoplam * kdvOrani;
        double genelToplam = toplamkdv + aratoplam;

        System.out.println("\t --- KODRİX MARKET ---");
        System.out.println("========================================");
        System.out.println("ÜRÜN \t\t ADET \t\t FİYAT");
        System.out.println("----------------------------------------");
        System.out.println(urun1_adi + "\t\t" + "x" + urun1_adet +"\t\t" +urun1_toplam +" TL");
        System.out.println(urun2_adi + "\t\t" + "x" + urun2_adet +"\t\t" +urun2_toplam +" TL");
        System.out.println("----------------------------------------");
        System.out.println("Ara Toplam:" + "\t\t\t" +urun2_toplam +" TL");
        System.out.println("KDV (%18):" + "\t\t\t" + toplamkdv +" TL");
        System.out.println("========================================");
        System.out.println("Genel Toplam:" + "\t\t\t" + genelToplam +" TL");
    }
}
