import java.util.Scanner;

public class kalorien {
    public static void main(String[] args) {

        while(true) {

         Scanner sc = new Scanner(System.in);

         System.out.print("Bitte geben sie die Kalorien an: ");

         double kalorien = sc.nextInt();

         double kjoule = kalorien * 4.1876;

         System.out.println(kalorien + " Kalorien in kjoule sind: " + kjoule);


         break;


        }

    }
}