import java.util.Scanner;
import java.util.Random;

public class SchereSteinPapier {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Boolean gameactive = true;
        
        while(gameactive) {

        Random zufall = new Random();
        int Bot = zufall.nextInt(3) + 1;

        System.out.print("Wähle: (1) Schere  (2) Stein  (3) Papier ");

        int user = scanner.nextInt();

        if (user > 3) {

            System.out.println("Bitte nur 1-3 auswählen!");
            continue;
        }

        System.out.println();

        if ( user == Bot) {

            System.out.println(" Unentschieden ");
            

        } else if (user == 1 && Bot == 2) {

            System.out.println(" Du Verlierst ");
            
        } else if ( user == 2 && Bot == 1) {

            System.out.println(" Du Gewinnst ");

        } else if ( user == 1 && Bot == 3) {

            System.out.println(" Du Gewinnst ");

        } else if ( user == 3 && Bot == 1){

            System.out.println("Du Verlierst");

        } else if ( user == 2 && Bot == 3) {

            System.out.println("Du Verlierst");

        } else if ( user == 3 && Bot == 2) {

            System.out.println("Du Gewinnst");

        }
        System.out.println();

        System.out.println(" Willst du erneut spielen? ja/nein");
        String eingabe = scanner.next();

        if (eingabe.equals("nein")) {

            System.out.println("Oke ciao :)");
            gameactive = false;
        
        } 




        }

        




    }
}
