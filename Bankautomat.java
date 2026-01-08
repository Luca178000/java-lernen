import java.util.Scanner;


public class Bankautomat {
    public static void main(String[] args) {
        //menü einzahlen auszahlen kontostand exit
        //einzahlen aber nu positive beträge
        //auszahlen nur positive beträge und nur wenn geld reicht

        Scanner scanner = new Scanner(System.in);
        int kontostand = 100;
        boolean gameactive = true;

        while(gameactive) {

            System.out.println("(1) Kontostand  (2) Einzahlen  (3) Auszahlen  (4) Exit");
            int eingabe = scanner.nextInt();

            switch(eingabe) {

                case 1:

                    System.out.println("");
                    System.out.println("Ihr Kontostand beträgt: " + kontostand);
                    break;

                case 2:

                    while(true) {

                     System.out.println("");
                     System.out.print("Wieviel Geld möchten sie einzahlen?: ");
                     int einzahlung = scanner.nextInt();

                        if (einzahlung <= 0) {

                         System.out.println("");
                         System.out.println("Bitte mindestens 1 Euro einzahlen.");

                        } else if (einzahlung > 0) {

                         kontostand = kontostand + einzahlung;
                         System.out.println("");
                         System.out.println("Ihr neuer Kontostand ist nun: " + kontostand);
                         break;

                        }

                    }
                    break;

                case 3:

                    while(true) {

                     System.out.println("");
                     System.out.println("Ihr Kontostand beträgt: " + kontostand);
                     System.out.println("");
                     System.out.print("Wieviel Geld möchten sie auszahlen?: ");
                     int auszahlung = scanner.nextInt();

                        if (auszahlung <= 0) {

                          System.out.println("");
                          System.out.println("Sie müssen einen gültigen betrag eingeben!");

                        } else if (auszahlung > kontostand) {

                          System.out.println("");
                          System.out.println("Sie können nicht mehr als " + kontostand + " auszahlen!");

                        } else if (auszahlung > 0) {

                          kontostand = kontostand - auszahlung;
                          System.out.println("");
                          System.out.println("Ihr neuer Kontostand beträgt: " + kontostand);
                          break;

                        } else {

                          System.out.println("");
                          System.out.println("Fehler! stellen sie sicher dass sie eine gültige zahl eingegeben haben");

                        }

                    }
                    break;

                case 4:

                System.out.println("");
                System.out.println("tschüss :)");

                gameactive = false;
                break;

                   

            }




        }

    }
}
