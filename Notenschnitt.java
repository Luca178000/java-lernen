import java.util.Scanner;

public class Notenschnitt {
    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);

        int[] Noten = new int[5];

        for(int i = 0; i < 5; i++) {

            
            boolean richtig = false;

            while (!richtig) {

                System.out.println("Bitte geben sie die " + i + " Note ein: ");
                int eingabe = scanner.nextInt();


                if (eingabe > 6) {

                    System.out.println("Bitte geben sie nur eine Note von 1-6 ein");

                } else if (eingabe < 1) {

                    System.out.println("Bitte geben sie nur eine Note von 1-6 ein");

                } else {
 
                   Noten[i] = eingabe;
                   richtig = true;
                }
            }
        }

        double Notenschnitt = 0;

        for(int n = 0; n < Noten.length; n++) {

            Notenschnitt += Noten[n];

        }

        Notenschnitt /= Noten.length;

        System.out.println("Dein Notenschnitt ist:" + Notenschnitt);



       
    }
}
