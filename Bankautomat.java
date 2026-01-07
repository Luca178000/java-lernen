import java.util.Scanner;

public class Bankautomat {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int Kontostand = 100;
        boolean gameactive = true;

        while (gameactive) {

          
           System.out.println();
           System.out.print("Was möchtest du machen? ");
           System.out.println("(1) Einzahlen  (2) Auszahlen  (3) Kontostand (4) Exit ");

           int auswahl = scanner.nextInt();

            switch(auswahl) {

               case 1: 
                   System.out.println("Wieviel Geld willst du einzahlen?");
                   int einzahlen = scanner.nextInt();

                    if (einzahlen <= 0) {

                      System.out.println("Du kannst nur 1 euro oder mehr einzahlen");
                      break;

                    } else {
                      Kontostand = einzahlen + Kontostand;
                      System.out.println("dein neuer Kontostand: " + Kontostand);
                      break;
           
                    }                      

                case 2: 
                 
                   System.out.println("Wieviel Geld möchtest du auszahlen?");
                   int auszahlen = scanner.nextInt();

                    if (auszahlen <= 0) {
                        System.out.println("Du kannst nur über 0 euro abheben");
                        break;

                    } else if (auszahlen > Kontostand) {

                     System.out.println("Du kannst nur maximal " + Kontostand + " abheben");
                     break;

                    } else {
                      Kontostand = Kontostand - auszahlen;
                      System.out.println("dein neuer Kontostand: " + Kontostand);
                      break;
                    }

                case 3:
                    System.out.println("Dein Kontostand beträgt: " + Kontostand);
                    break;

                 case 4:
                    System.out.println("ciao :)");
                    gameactive = false;
                    break;

                default: 
                    System.out.println();
                    System.out.println("Bitte wähle eine gültige Option");


            }
        }
    }
}
