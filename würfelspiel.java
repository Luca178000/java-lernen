import java.util.Scanner;


public class würfelspiel {
    
    public static void main(String[] args) {

        int gesamtpunkte = 0;
        Scanner scanner = new Scanner(System.in);

        while (gesamtpunkte < 50) {

            while (true) {

                System.out.println("ihre gesamtpunkte sind: " + gesamtpunkte);

                int rundenpunkte = 0;

                while (true) {

                 
                 int würfelzahl = (int)(Math.random() * (7) + 1);
                 System.out.println("sie haben " + würfelzahl + " gewürfelt");

                 rundenpunkte = rundenpunkte + würfelzahl;
                 System.out.println("ihre gesamtpunkte sind nun: " + gesamtpunkte + rundenpunkte );

                 System.out.print("Wollen sie erneut  würflen? ja/nein: ");
                 String antwort = scanner.next();

                     
                    if (antwort.equals("nein")) {

                      gesamtpunkte = gesamtpunkte + rundenpunkte;
                      break;

                    }

                }



            }





        }
        


    }

}
