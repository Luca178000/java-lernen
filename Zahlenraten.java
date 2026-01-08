import java.util.Random;
import java.util.Scanner;
import java.util.random.*;


public class Zahlenraten {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean gameactive = true;
        

        while(gameactive) {

            boolean gewonnen = false;
            int zufallszahl = new Random().nextInt(100);

            while (!gewonnen) {

                System.out.println();
                System.out.print(" Bitte geben sie eine Zahl ein: ");
                int eingabe = scanner.nextInt();

                if (eingabe > zufallszahl) {

                    System.out.println();
                    System.out.println(" zu Hoch! ");

                } else if (eingabe < zufallszahl) {

                    System.out.println();
                    System.out.println(" zu niedrig! ");

                } else if ( eingabe == zufallszahl){

                    gewonnen = true;
                    System.out.println();
                    System.out.println(" Super! richtig geraten. ");
                    
                }
            }
                
            
            System.out.println();
            System.out.print(" Willst du erneut spielen? ja/nein:  ");
            
            String antwort = scanner.next();

            if (antwort.equals("nein")) {

             System.out.println();
             System.out.println("ciao :)");
             gameactive = false;

            } if (antwort.equals("ja")) {

                System.out.println();
                System.out.println(" neue Zahl wird generiert..... ");
                System.out.println();

            }




        }



    }
}


