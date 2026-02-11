import java.util.Scanner;

public class Primzahlen {
    public static void main(String[] args) {

        boolean gameactive = true;
        Scanner scanner = new Scanner(System.in); 
        

        //TODO: primzahl fixen
        
        while (gameactive) {

         System.out.print("Bitte geben sie eine zahl ein: ");

         int input = scanner.nextInt();

         if (input % input == 0 || input % 2 == 0) {

            System.out.println("es ist eine primzahl");


         }





        }




    } 
}
