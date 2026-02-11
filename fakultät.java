import java.util.Scanner;

public class fakultät  {


    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Bitte geben sie eine zahl ein: ");
        int input = scanner.nextInt();

        int ergebnis = 1;

        for (int i=1; i <= input; i++) {

             
            ergebnis = ergebnis * i;


        }
        System.out.println("Fakultät ist: " + ergebnis);


        

    }
    
}
