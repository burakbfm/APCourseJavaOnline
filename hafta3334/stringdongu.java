package hafta3334;

class stringdongu {
    public static void main(String[] args) {
        String cumle = "Merhabalar benim adım Burak. En yakın arkadaşımın adıda Ahmet.";
        int sesliHarfSayisi = 0;

        for (int i = 0; i < cumle.length(); i++) {
            String harf = cumle.substring(i,i+1);

            // if (harf.equalsIgnoreCase("a")) { //harf.equals("a") || harf.equals("A")
            //     toplam_a++;
            // }
            if (harf.equalsIgnoreCase("a") || harf.equalsIgnoreCase("e") ||
                harf.equalsIgnoreCase("ı") || harf.equalsIgnoreCase("i") ||
                harf.equalsIgnoreCase("o") || harf.equalsIgnoreCase("ö") ||
                harf.equalsIgnoreCase("u") || harf.equalsIgnoreCase("ü")) {
                
                sesliHarfSayisi++;
            }
        }
        System.out.println(cumle + " | Cümlesinde toplam " + sesliHarfSayisi + " tane sesli harf vardır.");

    }
    
}