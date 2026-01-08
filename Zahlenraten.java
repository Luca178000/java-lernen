import java.util.Random;
import java.util.Scanner;
import java.util.random.*;


public class Zahlenraten {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean gameactive = true;
        boolean gewonnen = false;

        while(gameactive) {

            int zufallszahl = new Random().nextInt(100);
            
            int versuche = 0;

            while (gewonnen == false) {

                versuche++;

                System.out.print(" Bitte geben sie eine Zahl ein: " + zufallszahl);
                int eingabe = scanner.nextInt();

                if (eingabe > zufallszahl) {

                    System.out.println(" zu Hoch! ");

                    

                } else if (eingabe < zufallszahl) {

                    System.out.println(" zu niedrig! ");

                } else if ( eingabe == zufallszahl) {

                    System.out.println(" Super! richtig geraten. ");
                    gewonnen = true;


                    System.out.println(" Willst du erneut spielen? ja/nein");

                    String antwort = scanner.nextLine();

                    if(antwort == "nein") {

                        System.out.println("ciao :)");
                        gameactive = false;
                    }


                } 



             



            }


        }



    }
}
