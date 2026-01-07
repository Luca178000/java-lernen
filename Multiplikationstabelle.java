import java.util.Scanner;

public class Multiplikationstabelle {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Gebe eine zahl ein die du multipliziert haben möchtest: ");
        System.out.println();

        int eingabe = scanner.nextInt();

        System.out.println();
        System.out.println("Multiplikationstabelle:");
        System.out.println();

        for (int i = 1; i <= 10; i++) {

            System.out.println(eingabe + " * " + i + " = " + eingabe * i );

        }


    }
}
