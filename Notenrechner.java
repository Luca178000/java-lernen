import java.util.Scanner;

public class Notenrechner {
    public static void main(String[] args) {
        
        Scanner Eingabe = new Scanner(System.in);

        System.out.print("Bitte Punkteanzahl eingeben:");

        int Punktezahl = Eingabe.nextInt();

        if (Punktezahl >= 90) {

            System.out.println("Du Hast die Note 1!");

        } else if (Punktezahl >= 75) {

            System.out.println("Du hast die Note 2!");

        } else if (Punktezahl >= 60) {

            System.out.println("Du hast die Note 3!");

        } else if (Punktezahl >= 45) {

            System.out.println("Du hast die note 4!");

        } else {

            System.out.println("Du hast die Note 5!");

        }


    }
}
