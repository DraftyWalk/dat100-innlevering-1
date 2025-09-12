import java.util.Scanner;

public class Fakultet {
    public static void main(String[] args){
        System.out.println("Skriv inn et heltall");
        Scanner sc = new Scanner(System.in);
        int fakultet = sc.nextInt();
        int resultat = 1;
        for (int i = 1; i <= fakultet;i++){
            resultat = resultat * i;
        }

        System.out.println(fakultet + "! = " + resultat);
    }
}