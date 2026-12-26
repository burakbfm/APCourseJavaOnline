package hafta3132;

import hafta2324.elseif;

public class gorev2 {
    public static void main(String[] args) {
        // Bu problem, döngü ve koşullu ifadeleri mükemmel bir şekilde birleştirir.

        // Görev: 1’den 100’e kadar olan sayıları ekrana yazdıran bir program yazın. Ancak:
        // - Sayı 3’e tam bölünüyorsa, sayının kendisi yerine “Fizz” yazdırın.
        // - Sayı 5’e tam bölünüyorsa, sayının kendisi yerine “Buzz” yazdırın.
        // - Sayı hem 3’e hem de 5’e tam bölünüyorsa, “FizzBuzz” yazdırın.

        // for, if else , %
        
        for (int i = 1; i <= 100; i++) {
            if (i % 5 == 0 && i % 3 == 0) {
                System.out.println(i + " FizzBuzz");
            } else if (i % 3 == 0) {
                System.out.println(i + " Fizz");
            } else if (i % 5 == 0) {
                System.out.println(i + " Buzz");
            }
        }

    }
}
