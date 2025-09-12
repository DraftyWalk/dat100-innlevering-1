import java.util.Scanner;

public class Karakterskala {
    public static void main(String[] args) {
        for(int i = 0; i< 10; i++){
            System.out.println("Hva er poengsummen din?");
            Scanner sc = new Scanner(System.in);
            int poengsumm = sc.nextInt();
            String karakter = "";
            if (poengsumm < 0 || poengsumm > 100) {
                System.out.println("du har en poengsumm som ikkje er oppnåelig");
                i -= 1;
            } else {
                if (poengsumm >= 0 && poengsumm <= 39) {
                    karakter = "F";
                }else if (poengsumm >= 40 && poengsumm <= 49) {
                    karakter = "E";
                } else if (poengsumm >= 50 && poengsumm <= 59) {
                    karakter = "D";
                } else if (poengsumm >= 60 && poengsumm <= 79) {
                    karakter = "C";
                } else if (poengsumm >= 80 && poengsumm <= 89) {
                    karakter = "B";
                } else {
                    karakter = "A";
                }

                System.out.println("med " + poengsumm + " poeng, får du karakteren " + karakter);
            }
        }
    }
}