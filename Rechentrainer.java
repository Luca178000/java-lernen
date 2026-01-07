import java.util.Scanner;
import java.util.Random;

public class Rechentrainer {
    public static void main(String[] args) {

        Random zufall = new Random();
        Scanner scanner = new Scanner(System.in);

        Boolean gameactive = true;

        while (gameactive) {


            int zahl1 = zufall.nextInt(100) + 1;
            int zahl2 = zufall.nextInt(100) + 1;

            Boolean gewonnen = false;
            int Versuche = 0;

            while(!gewonnen) {

             Versuche++;

             System.out.println();
             System.out.print("Was ist " + zahl1 + " + " + zahl2 + " ? ");

             int eingabe = scanner.nextInt();

             if (eingabe == (zahl1 + zahl2)) {

                System.out.println();
                System.out.println("Richtig! Du hast " + Versuche + " Versuche gebraucht");
                gewonnen = true;

             } else {

                System.out.println("Falsch");

             }
        
            


            }

         

            System.out.println();
            System.out.println("Willst du erneut spielen? ja/nein");

            String antwort = scanner.next();

            if (antwort.equals("nein")) {

                System.out.println("oke tschüss :)");
                gameactive = false;

            } 
            

            
        }

        

       
         

    }
}
