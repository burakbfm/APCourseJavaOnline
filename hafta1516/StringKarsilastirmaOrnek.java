package hafta1516;

public class StringKarsilastirmaOrnek {
    public static void main(String[] args) {
        String s1 = new String("Java");
        String s2 = new String("Java");
        String s3 = "Java"; // Literal
        String s4 = "Java"; // Literal (Java bunu optimize eder, s3 ile aynı nesneyi kullanıcak.)

        // == operatörünün tehlikesi
        System.out.println("s1 == s2: " + (s1 == s2)); // false (Farklı Nesneler)
        System.out.println("s3 == s4: " + (s3 == s4)); // true (Aynı Nesneler)

        // Doğru Yol: .equals() metodu
        System.out.println("s1.equals(s2): " + (s1.equals(s2))); // true (İçerikler Aynı)

        // compareTo() örneği
        String kelimeA = "Armut";
        String kelimeB = "Brokoli";
        
        System.out.println("Armut.compareTo(Armut): " + (kelimeA.compareTo(kelimeA)));
        System.out.println("Armut.compareTo(Brokoli): " + (kelimeA.compareTo(kelimeB)));
        System.out.println("Brokoli.compareTo(Armut): " + (kelimeB.compareTo(kelimeA)));

     }
    
}
