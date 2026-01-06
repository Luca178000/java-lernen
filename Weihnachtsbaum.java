import java.util.Scanner;

public class Weihnachtsbaum {
    public static void main(String[] args) {
     
      Scanner Eingabe = new Scanner(System.in);
       
      System.out.print("Höhe eingeben: ");

      int Höhe = Eingabe.nextInt();
       
      for ( int zeile = 1; zeile <= Höhe; zeile++) {   // Schleife die bis Höhe zählt
 


       for ( int l = Höhe - zeile; l > 0;l--) {   // Schleife leerzeichen zählt von höhe minus zeile bis 0              
        
        System.out.print(" ");

       }
       
        
       for (int s = 1 ; s <= zeile * 2 - 1; s++) {     // Schleife die zeiile * 2 - 1 rechnet      
        
        System.out.print("*");

       }
      
       System.out.println();

        
      }

      for (int stamm = Höhe - 1; stamm > 0; stamm--  ) {  //schleife die stamm erstellt 
        
        System.out.print(" ");
        
      }

      System.out.println("|");
    }
}
