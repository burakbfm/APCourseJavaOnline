package hafta2728;

public class hayvantahmin {
    public static void main(String[] args) {
        // if, if else, if-else if, && ve, || veya, ! değilse, nested if

        // en az 4 5 tane bu tarz sorular hazırlayın ve nestef if ile  soruların cevaplarına göre ekrana hayvanları yazdırın.
        boolean dortAyakliMi = true;
        boolean ucabiliyorMu = false;
        boolean evcilMi = false;

        if (dortAyakliMi) {
            if (evcilMi) {
                dört ayaklı evcil bir haycan
            } else {
                dört ayaklı evcil olmayan hayvan
            }
        } else {
            if (ucabiliyorMu) {
                if (evcilMi) {
                    dört ayaklı olmayan uçabilen evcil bir hayvan
                } else {
                    dört ayaklı olmayan uçabilen evcil olmayan bir hayvan
                }
            } else {
                if (evcilMi) {
                    dört ayaklı olmayan uçamayan evcil bir hayvan
                } else {
                    dört ayaklı olmayan uçamayan evcil olmayan bir hayvan 
                }
            }
        }
    }
}
