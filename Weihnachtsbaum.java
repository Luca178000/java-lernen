import java.util.Scanner;

public class Weihnachtsbaum {
  public static void main(String[] args) {
     
    Scanner scanner = new Scanner(System.in);
    System.out.print("Höhe eingeben: ");
    int Eingabe = scanner.nextInt();

       
    for ( int zeile = 1; zeile <= Eingabe; zeile++) {   
 
      for ( int l = Eingabe - zeile; l > 0;l--) {           
        
        System.out.print(" ");

      }
       
        
      for (int s = 1 ; s <= zeile * 2 - 1; s++) {
        System.out.print("*");

      }
      
      System.out.println();

        
    }

    for (int stamm = Eingabe - 1; stamm > 0; stamm--  ) { 
        
     System.out.print(" ");
        
    }

    System.out.println("|");
  }
}
