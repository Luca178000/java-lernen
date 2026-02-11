import java.util.Scanner;

public class runterzählen {
    
    public static void main(String[] args) {
        

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("geben sie ihr startkapital ein: ");

            double kapital = scanner.nextInt();

           

            for ( int i = 1; i < 9; i++) {


                kapital = kapital * 1.03;
                System.out.println("ihr kapital beträgt im " + i + "jahr: " + kapital );

            }




        }


        
    }
}
