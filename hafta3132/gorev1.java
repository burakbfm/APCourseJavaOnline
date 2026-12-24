package hafta3132;

public class gorev1 {
    public static void main(String[] args) {
        // Daha önce while ile yazdığınız:
        // - “2’den 20’ye kadar çift sayılar” ve 
        // - “10’dan 1’e geriye sayım”
        // programlarını, bu sefer for döngüsü kullanarak yeniden yazın.

        for (int i = 2; i <=20; i+=2) {
            System.out.println("1 - 20' ye kadar olan çift sayılar: " + i);
        }

        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }
    }
    
}
