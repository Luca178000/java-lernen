import java.util.Scanner;
import java.util.Random;

public class Zahlenraten {
    public static void main(String[] args) {
       boolean gameactive = true;

        while(gameactive == true) {

          
          Random zufall = new Random();
          int geheimzahl = zufall.nextInt(100) + 1;
          int versuche = 0;
        
          Scanner Scanner = new Scanner(System.in);

          Boolean gewonnen = false; 

            while( gewonnen == false ) {

              versuche++; 

              System.out.print("Bitte raten sie eine Zahl : ");

              int geratenezahl = Scanner.nextInt();

                if ( geratenezahl == geheimzahl) {

                 System.out.println("Richtig geraten " + " du hast " + versuche + " versuche gebraucht");
                 gewonnen = true;

                } else if ( geratenezahl < geheimzahl) {

                    System.out.println(" zu niedrig ");
                    
                } else {

                    System.out.println(" zu Hoch ");
                   
                }
            }

            System.out.println("willst du erneut spielen? ja/nein");
            String Eingabe = Scanner.next();

            if ( Eingabe.equals( "nein")) {

                System.out.println("Oke tschüss :) ");
                gameactive = false;

            } else {

                continue;

            }

            
        }
    }
}
