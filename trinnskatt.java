import java.util.Scanner;

public class trinnskatt {
    public static void main(String[] args){
        System.out.println("Hva er bruttoinntekten din?");
        Scanner sc = new Scanner(System.in);
        double inntekt = sc.nextDouble();
        double skatt = 0;
        double betalt = 0;

        if(inntekt > 217401 && inntekt < 306050){
            skatt = inntekt * 0.014;
            betalt = inntekt - skatt;
        } else if (inntekt > 306051 && inntekt < 697150) {
            skatt = inntekt * 0.04;
            betalt = inntekt - skatt;
        } else if (inntekt > 697150 && inntekt < 942400) {
            skatt = inntekt * 0.137;
            betalt = inntekt - skatt;
        } else if (inntekt > 942400 && inntekt < 1410750 ) {
            skatt = inntekt * 0.167;
            betalt = inntekt - skatt;
        } else if (inntekt > 1410750) {
            skatt = inntekt * 0.177;
            betalt = inntekt - skatt;
        } else {
            skatt = 0;
            betalt = inntekt;
        }

        System.out.println("du betaler " + skatt + " i skatt og får " + betalt + " etter skattetrekket ");
    }

}